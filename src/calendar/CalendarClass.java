package calendar;
import comparator.NumberOfTopicsInCommonComparator;
import constants.AccountType;
import constants.EventPriority;
import constants.Response;
import exceptions.*;
import calendar.event.*;
import calendar.account.*;
import java.time.LocalDateTime;
import java.util.*;

public class CalendarClass implements CalendarSystem {
    /**
     * Map of accounts.
     * Key - email, Value - account
     */
    private final Map<String,Account> accounts;

    /**
     * List of created events.
     */
    private final List<Event> events;

    /**
     * Map of events, given the topic.
     * Key - topic, Value - list of events
     */
    private final Map<String,List<Event>> topics;

    /**
     * Constructor of the Calendar System Class.
     */
    public CalendarClass() {
        this.accounts = new HashMap<>();
        this.events = new ArrayList<>();
        this.topics = new HashMap<>();
    }

    @Override
    public void registerAccount(String email, String type)
            throws AccountAlreadyExists, InvalidTypeException {
        if(existsAccount(email)) throw new AccountAlreadyExists();
        AccountType accType = AccountType.fromString(type.toUpperCase());
        switch(accType) {
            case MANAGER -> accounts.put(email, new ManagerAccount(email));
            case STAFF -> accounts.put(email, new StaffAccount(email));
            case GUEST -> accounts.put(email, new GuestAccount(email));
            default -> throw new InvalidTypeException();
        }
    }

    @Override
    public Iterator<Account> accountsIterator()
            throws NoAccountsRegisteredException {
        if(!hasAccounts()) throw new NoAccountsRegisteredException();
        SortedMap<String, Account> sortedAccounts = new TreeMap<>(accounts);
        return sortedAccounts.values().iterator();
    }

    @Override
    public void createEvent(String hostEmail, String name, String priority, LocalDateTime date, List<String> topics)
            throws NonExistentAccountException, InvalidPriorityException, CantCreateEventsException,
            CantCreateHighPriorityEventsException, EventAlreadyExistsInAccount, AccountIsBusyException {
        if(!existsAccount(hostEmail)) throw new NonExistentAccountException();
        if(!isValidPriority(priority)) throw new InvalidPriorityException();
        if(hostHasEvent(hostEmail,name)) throw new EventAlreadyExistsInAccount();
        if(accountIsBusy(hostEmail,date)) throw new AccountIsBusyException();

        Account host = findAccount(hostEmail);
        Event event = host.createEvent(name,priority,date,topics);
        events.add(event);
        addTopics(event,topics);
    }

    @Override
    public Iterator<Event> eventsOnAccountIterator(String email)
            throws NonExistentAccountException,AccountHasNoEventsException {
        if(!existsAccount(email)) throw new NonExistentAccountException();
        if(!accountHasEvents(email)) throw new AccountHasNoEventsException();

        Account acc = findAccount(email);
        return acc.eventsIterator();
    }

    @Override
    public void inviteToEvent(String inviteeEmail, String hostEmail, String eventName)
            throws StaffAcceptsInviteException, StaffRejectAlreadyAcceptedException,
            StaffAcceptsAndCancelsEventException, NonExistentAccountException, AlreadyInvitedException,
            AlreadyAttendingAnotherEventException, StaffAlreadyAttendingHighPriorityException,
            StaffAcceptsAndRejectsInvitationsException, NonExistentEventOnAccount {

        if(!existsAccount(hostEmail) || !existsAccount(inviteeEmail)) throw new NonExistentAccountException();
        if (!hostHasEvent(hostEmail,eventName)) throw new NonExistentEventOnAccount();
        if (isOnInvitationList(eventName,hostEmail,inviteeEmail)) throw new AlreadyInvitedException();

        Event event = findEvent(eventName, hostEmail);
        Account invitee = findAccount(inviteeEmail);

        if (isStaff(invitee) && isOfHighPriority(event))
            handleStaffSpecificInvitation(invitee,event);
        else if (isInviteeAttendingAnotherEvent(eventName,hostEmail,inviteeEmail))
            throw new AlreadyAttendingAnotherEventException();

        else event.invite(invitee);
    }

    @Override
    public void respondToInvitation(String inviteeEmail, String hostEmail, String eventName, String response)
            throws NonExistentAccountException, NonExistentEventOnAccount, AlreadyRespondedException,
            InvalidResponseException, NotOnTheInvitationListException, AccountAcceptsAndRejectsInvitationsException {

        if(!existsAccount(hostEmail) || !existsAccount(inviteeEmail)) throw new NonExistentAccountException();
        if(!isValidResponse(response)) throw new InvalidResponseException();
        if(!hostHasEvent(hostEmail, eventName)) throw new NonExistentEventOnAccount();
        if(!isOnInvitationList(eventName,hostEmail,inviteeEmail)) throw new NotOnTheInvitationListException();
        if(inviteeHasResponded(inviteeEmail,eventName,hostEmail)) throw new AlreadyRespondedException();

        Account invitee = findAccount(inviteeEmail);
        Event e = findEvent(eventName,hostEmail);
        LocalDateTime d = e.getDate();

        if(acceptedInvitation(response) && wasInvitedToSameDate(invitee,d)) {
            List<Event> others = invitee.invitationsToSameDate(d,e);
            acceptInvitationAndRejectOthers(invitee,e,others);
            throw new AccountAcceptsAndRejectsInvitationsException();
        }
        invitee.respondToInvitation(e,response);
    }

    @Override
    public Iterator<Account> eventInvitationsStatus(String hostEmail, String eventName)
            throws NonExistentAccountException, NonExistentEventOnAccount {
        if(!existsAccount(hostEmail)) throw new NonExistentAccountException();
        if(!hostHasEvent(hostEmail, eventName)) throw new NonExistentEventOnAccount();

        Event e = findEvent(eventName,hostEmail);
        return e.invitationList();
    }

    @Override
    public Iterator<Event> sortedEventListByTopic(List<String> givenTopics)
            throws NoTopicsException {
        SortedSet<Event> tmp = new TreeSet<>(new NumberOfTopicsInCommonComparator(givenTopics));
        for (String topic : givenTopics)
            if (topics.containsKey(topic))
                tmp.addAll(topics.get(topic));

        if(tmp.isEmpty()) throw new NoTopicsException();
        return tmp.iterator();
    }

    @Override
    public LocalDateTime getEventDate(String eventName, String hostEmail) {
        Event event = findEvent(eventName,hostEmail);
        return event.getDate();
    }

    @Override
    public Iterator<Event> sameDateInvitations(String inviteeEmail, String hostEmail, String eventName) {
        Account invitee = findAccount(inviteeEmail);
        Event event = findEvent(eventName, hostEmail);
        return invitee.invitationsToSameDate(event.getDate(),event).iterator();
    }

    @Override
    public Iterator<String> nonExistentAccounts(String email1, String email2) {
        List<String> nullAccounts = new ArrayList<>();
        if(!existsAccount(email1))
            nullAccounts.add(email1);
        if(!existsAccount(email2))
            nullAccounts.add(email2);
        return nullAccounts.iterator();
    }


    /*---------------- PRIVATE METHODS ----------------*/

    /**
     * Checks if there is accounts registered in the system.
     * @return True if there is at least one, false otherwise.
     */
    private boolean hasAccounts() {
        return !accounts.isEmpty();
    }

    /**
     * Checks if the system already has an account
     * registered with 'email'.
     * @param hostEmail Email.
     * @return True if it has, false otherwise.
     */
    private boolean existsAccount(String hostEmail) {
        return accounts.containsKey(hostEmail);
    }


    /**
     * Checks if 'priority' is an available event priority of the program.
     * @param priority Event's priority.
     * @return True if it is, false otherwise.
     */
    private boolean isValidPriority(String priority) {
        return !EventPriority.fromString(priority).equals(EventPriority.INVALID);
    }

    /**
     * Checks if account registered with email is host for an event called 'eventName'.
     * @param email Email of the account.
     * @param eventName Name of the event.
     * @return True if it is, false otherwise.
     */
    private boolean hostHasEvent(String email, String eventName) {
        Account acc = findAccount(email);
        return acc.isHostForThisEvent(eventName,email);
    }

    /**
     * Checks if account registered with email is busy at a specific date.
     * @param email Email of the account.
     * @param date Date.
     * @return True if it is, false otherwise.
     */
    private boolean accountIsBusy(String email, LocalDateTime date) {
        Account acc = findAccount(email);
        return acc.isBusy(date);
    }


    /**
     * Finds account with email 'email'.
     * @param email Given email.
     * @return Email's account if it exists, null otherwise.
     */
    private Account findAccount(String email) {
        return accounts.get(email);
    }

    /**
     * For each topic of the event, the event is added to a LinkedList, inside the hash Map
     * @param event specific event
     * @param eventTopics topics of the event
     */
    private void addTopics(Event event,List<String> eventTopics) {
        for (String topic : eventTopics) {

            if (topics.containsKey(topic)) this.topics.get(topic).add(event);
            else {
                topics.put(topic, new LinkedList<>());
                topics.get(topic).add(event);
            }
        }
    }

    /**
     * Checks if account is invited to an event or if it is
     * host of an event.
     * @param email Account's email.
     * @return True if it is, false otherwise.
     */
    private boolean accountHasEvents(String email) {
        Account acc = findAccount(email);
        return acc.hasEvents();
    }

    /**
     * Checks if invitee is on the invitations list of the event.
     * @param eventName Name of the event.
     * @param hostEmail Host of the event.
     * @param inviteeEmail Invitee.
     * @return True if it is, false otherwise.
     */
    private boolean isOnInvitationList(String eventName, String hostEmail, String inviteeEmail) {
        Account a = findAccount(inviteeEmail);
        return a.isInvited(eventName,hostEmail);
    }

    /**
     * Gets event from the system  by its identifiers.
     * @param eventName Event's name.
     * @param hostEmail Event's host account.
     * @return The specific event if it exists, null otherwise.
     */
    private Event findEvent(String eventName, String hostEmail) {
        for(Event event : events)
            if(event.getName().equals(eventName) && event.getHost().getEmail().equals(hostEmail))
                return event;
        return null;
    }

    /**
     * Checks if account is a Staff account.
     * @param acc Account.
     * @return true if it is, false otherwise
     */
    private boolean isStaff(Account acc) {
        return acc instanceof Staff;
    }

    /**
     * Checks if an event is of high priority.
     * @param event Event.
     * @return True if it is, false otherwise.
     */
    private boolean isOfHighPriority(Event event) {
        return event.isHighPriority();
    }

    /**
     * Auxiliary method of the invite command.
     * Handles the specific case where the invited account is a staff account and the event
     * which the invitation refers to is of high priority.
     * @param invitee Invited account.
     * @param event Event which the invitation refers to.
     * @throws StaffAlreadyAttendingHighPriorityException When the Staff account is already attending another event of
     * high priority at the same date of the event of the invitation.
     * @throws StaffAcceptsInviteException When the invitee is a Staff account and the event has high priority.
     * @throws StaffRejectAlreadyAcceptedException When handling the case where the account is busy.
     * @throws StaffAcceptsAndCancelsEventException When handling the case where the account is busy.
     * @throws StaffAcceptsAndRejectsInvitationsException When handling the case where the account was invited for
     * other(s) events that occur at the same time as the one which it is being invited to.
     */
    private void handleStaffSpecificInvitation(Account invitee, Event event)
            throws StaffAlreadyAttendingHighPriorityException, StaffAcceptsInviteException,
            StaffRejectAlreadyAcceptedException, StaffAcceptsAndCancelsEventException,
            StaffAcceptsAndRejectsInvitationsException {
        LocalDateTime date = event.getDate();
        if (isAttendingHighPriorityEvent(invitee,date))
            throw new StaffAlreadyAttendingHighPriorityException();

        if (invitee.isBusy(date))
            handleInviteeIsBusy(invitee,event);
        else if (wasInvitedToSameDate(invitee,date))
            handleWasInvitedToSameDate(invitee,event);

        staffAcceptsInvitation(invitee,event);
        throw new StaffAcceptsInviteException();
    }

    /**
     * Checks if a staff account is attending a high priority event at a given date.
     * @param invitee Account.
     * @param d Date being consulted.
     * @return True if it is, false otherwise.
     */
    private boolean isAttendingHighPriorityEvent(Account invitee,LocalDateTime d) {
        Staff staff = (Staff) invitee;
        return staff.isAttendingPriorityEventAtDate(d);
    }

    /**
     * Auxiliary method of the invite command.
     * Handles the case where the staff account that is being invited is busy at a given date.
     * @param invitee Account being invited.
     * @param event Event which the invitation refers to.
     * @throws StaffAcceptsAndCancelsEventException When the Staff account automatically accepts an invitation to a high
     * priority event and has to cancel an event whose is the host for the same date.
     * @throws StaffRejectAlreadyAcceptedException When the Staff account automatically accepts an invitation to a high
     * priority event and has to reject an already accepted invitation for the same date.
     * @pre isStaff(invitee) && ifOfHighPriority(event);
     */
    private void handleInviteeIsBusy(Account invitee, Event event)
            throws StaffAcceptsAndCancelsEventException, StaffRejectAlreadyAcceptedException {
        LocalDateTime date = event.getDate();
        if (invitee.isHost(date)) {
            Event other = invitee.findAttendingEvent(date);
            cancelsEventAndAcceptsInvitation(other,invitee,event);
            throw new StaffAcceptsAndCancelsEventException(other.getName(),invitee.getEmail());
        }
        else {
            Event other = invitee.findAttendingEvent(date);
            Account otherHost = other.getHost();
            staffRejectsAcceptedInvitationAndAcceptsInvitation(invitee,date,event);
            throw new StaffRejectAlreadyAcceptedException(invitee.getEmail(),otherHost.getEmail(),other.getName());
        }
    }

    /**
     * Auxiliary method of the invite command.
     * Handles the case where the staff account that is being invited has invitations for events that
     * occur at the same time of the event which the account is being invited to.
     * @param invitee Invited account.
     * @param e Event which the invitation refers to.
     * @throws StaffAcceptsAndRejectsInvitationsException When the Staff account automatically accepts an invitation to
     * a high priority event and has to reject every other invitation for the same date.
     * @pre isStaff(invitee) && ifOfHighPriority(event);
     */
    private void handleWasInvitedToSameDate(Account invitee, Event e)
            throws StaffAcceptsAndRejectsInvitationsException {
        LocalDateTime date = e.getDate();
        List<Event> others = invitee.invitationsToSameDate(date,null);

        staffAcceptsInvitationAndRejectsOthers(others,invitee,e);
        throw new StaffAcceptsAndRejectsInvitationsException(others,invitee.getEmail());
    }

    /**
     * Cancels event: erases it from the system.
     * @param event Event being erased.
     */
    private void cancelEvent(Event event) {
        Account acc = event.getHost();
        Staff staff = (Staff) acc;
        staff.cancelEvent(event);
        events.remove(event);
    }

    /**
     * Rejects an accepted invitation from a specific date.
     * @param invitee Invited account.
     * @param date Date of the event that is being rejected.
     */
    private void rejectAcceptedInvitation(Account invitee, LocalDateTime date) {
        Event event = invitee.findAttendingEvent(date);
        invitee.rejectInvitation(event);
    }

    /**
     * Staff cancels Event and accepts high priority event
     * @param other Event to cancel
     * @param invitee Account
     * @param event Event to accept
     */
    private void cancelsEventAndAcceptsInvitation(Event other, Account invitee, Event event) {
        cancelEvent(other);
        staffAcceptsInvitation(invitee,event);
    }

    /**
     * Staff rejects various event's invitations, and accepts the high priority event
     * @param others List of events at the same time
     * @param invitee Account
     * @param event Event to accept
     */
    private void staffAcceptsInvitationAndRejectsOthers(List<Event> others, Account invitee, Event event) {
        invitee.rejectInvitations(others);
        staffAcceptsInvitation(invitee,event);
    }

    /**
     * Staff rejects the event, that had previously accepted, and accepts the high priority event
     * @param invitee Account
     * @param d Date of the events
     * @param e Event to accept
     */
    private void staffRejectsAcceptedInvitationAndAcceptsInvitation(Account invitee, LocalDateTime d, Event e) {
        rejectAcceptedInvitation(invitee, d);
        staffAcceptsInvitation(invitee,e);
    }

    /**
     * Checks if an account was has invitations for a specific date.
     * @param invitee Account.
     * @param date Date being searched.
     * @return True if it has, false otherwise.
     */
    private boolean wasInvitedToSameDate(Account invitee, LocalDateTime date) {
        return invitee.hasInvitationsForThisDate(date);
    }

    /**
     * Checks if an account being invited is already attending
     * another event at the same date of the event of the invitation.
     * @param eventName Event's name.
     * @param hostEmail Host's email.
     * @param inviteeEmail Invitee's email.
     * @return True if it is, false otherwise.
     */
    private boolean isInviteeAttendingAnotherEvent(String eventName, String hostEmail, String inviteeEmail) {
        Event event = findEvent(eventName,hostEmail);
        Account acc = findAccount(inviteeEmail);
        return acc.isBusy(event.getDate());
    }

    /**
     * Staff automatically accepts an invitation for an event of high priority.
     * @param invitee Invited staff account.
     * @param event Event which the account is being invited to.
     * @pre event.getPriority();
     */
    private void staffAcceptsInvitation(Account invitee, Event event) {
        event.invite(invitee);
        invitee.acceptInvitation(event);
    }

    /**
     * Checks if a given response is valid.
     * @param response Response.
     * @return True if it is, false otherwise.
     */
    private boolean isValidResponse(String response) {
        return !Response.fromString(response).equals(Response.INVALID);
    }

    /**
     * Checks if invitee already has responded to an invitation.
     * @param inviteeEmail Invitee's email.
     * @param eventName Event's name.
     * @param hostEmail Host's email.
     * @return True if it has, false otherwise.
     */
    private boolean inviteeHasResponded(String inviteeEmail, String eventName, String hostEmail) {
        Account acc = findAccount(inviteeEmail);
        Event e = findEvent(eventName,hostEmail);

        return acc.hasRespondedToInvitation(e);
    }

    /**
     * Checks if invitee has accepted the invitation.
     * @param response Response given.
     * @return True if it has, false otherwise.
     */
    private boolean acceptedInvitation(String response) {
        return response.equals(Response.ACCEPT.name().toLowerCase());
    }

    /**
     * Accepts an invitation and rejects all other invitations for events
     * that are going to take place at the same date.
     * @param invitee Invited account.
     * @param event Event of the invitation.
     * @param others List of other invitations.
     */
    private void acceptInvitationAndRejectOthers(Account invitee, Event event, List<Event> others) {
        invitee.rejectInvitations(others);
        invitee.acceptInvitation(event);
    }
}
