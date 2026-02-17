package calendar.account;
import constants.Response;
import exceptions.CantCreateEventsException;
import exceptions.CantCreateHighPriorityEventsException;
import calendar.event.*;
import java.time.LocalDateTime;
import java.util.*;

public abstract class AbstractAccount implements Account {

    /**
     * Email of the account (identifier).
     */
    private final String email;

    /**
     * Lists of events that the account was invited to.
     */
    protected List<Event> invitedEvents;

    /**
     * Map of events that the account is attending.
     * Key - date, Value - event.
     */
    protected Map<LocalDateTime, Event> attendingEvents;

    /**
     * Constructor of an Account Class.
     * @param email Account's email.
     */
    public AbstractAccount(String email) {
        this.email = email;
        attendingEvents = new HashMap<>();
        invitedEvents = new ArrayList<>();
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public Event createEvent(String eventName, String priority, LocalDateTime date, List<String> topics)
            throws CantCreateEventsException, CantCreateHighPriorityEventsException {
        throw new CantCreateEventsException();
    }

    @Override
    public Iterator<Event> eventsIterator() {
        return invitedEvents.iterator();
    }

    @Override
    public boolean isBusy(LocalDateTime date) {
        return attendingEvents.containsKey(date);
    }

    @Override
    public boolean isHost(LocalDateTime date) {
        Event e = attendingEvents.get(date);
        return e.getHost().equals(this);
    }

    @Override
    public Event findAttendingEvent(LocalDateTime date) {
        return attendingEvents.get(date);
    }

    @Override
    public void respondToInvitation(Event event, String response) {
        Response r = Response.fromString(response.toUpperCase());
        switch (r) {
            case ACCEPT -> acceptInvitation(event);
            case REJECT -> rejectInvitation(event);
        }
    }

    @Override
    public void acceptInvitation(Event event) {
        event.acceptInvitation(this);
        attendingEvents.put(event.getDate(), event);
    }

    @Override
    public void rejectInvitation(Event event) {
        if (event.getInvitationStatus(this).equalsIgnoreCase(Response.ACCEPT.name())) {
            event.decAccepted();
            attendingEvents.remove(event.getDate());
        }
        event.rejectInvitation(this);
    }


    @Override
    public void rejectInvitations(List<Event> invitations) {
        for (Event e : invitations)
            e.rejectInvitation(this);
    }

    @Override
    public List<Event> invitationsToSameDate(LocalDateTime date, Event event) {
        List<Event> ev = new ArrayList<>();
        for (Event e : invitedEvents)
            if(e.getDate().equals(date) && !e.equals(event))
                ev.add(e);

        return ev;
    }

    @Override
    public boolean isHostForThisEvent(String eventName, String email) {
        Event event = findEvent(eventName, email);
        return event != null && event.getHost().equals(this);
    }

    @Override
    public boolean hasEvents() {
        return !invitedEvents.isEmpty();
    }

    @Override
    public boolean isInvited(String eventName,String hostEmail) {
        Event event = findEvent(eventName,hostEmail);
        return event != null;
    }

    @Override
    public boolean hasInvitationsForThisDate(LocalDateTime date) {
        for (Event e : invitedEvents)
            if (e.getDate().equals(date) && !hasRespondedToInvitation(e))
                return true;
        return false;
    }

    @Override
    public boolean hasRespondedToInvitation(Event event) {
        String status = event.getInvitationStatus(this);
        return !status.equalsIgnoreCase(Response.NO_ANSWER.name());
    }

    @Override
    public void receiveInvitation(Invitation invitation) {
        invitedEvents.add(invitation.getEvent());
    }

    @Override
    public String getInvitationStatus(String eventName, String hostEmail) {
        Event e = findEvent(eventName,hostEmail);
        return e.getInvitationStatus(this);
    }

    @Override
    public void removeEvent(Event event) {
        invitedEvents.remove(event);
        attendingEvents.remove(event.getDate());
    }

    public Iterator<Event> attendingEventAtDate(LocalDateTime date, Event event) {
        List<Event> attending = new ArrayList<>();
        for(Event e : attendingEvents.values()) {
            if(e.getDate().equals(date) && !e.equals(event))
                attending.add(e);
        }
        return attending.iterator();
    }

    public Iterator<Event> hostingEvent(LocalDateTime date,Event event) {
        List<Event> hosting = new ArrayList<>();
        Iterator<Event> it = attendingEventAtDate(date,event);
        while(it.hasNext()) {
            Event e = it.next();
            if(e.getHost().equals(this) && !e.equals(event))
                hosting.add(e);
        }
        return hosting.iterator();
    }

    /********************* PRIVATE METHODS ****************************/

    /**
     * Gets event that the account was invited to, by its name and host.
     * @param eventName Name of the event.
     * @param hostEmail Email of the host of the event.
     * @return Event with such characteristics if it founds, null otherwise.
     */
    private Event findEvent(String eventName, String hostEmail) {
        for (Event event : invitedEvents) {
            if (event.getName().equals(eventName)
                    && event.getHost().getEmail().equals(hostEmail))
                return event;
        }
        return null;
    }
}
