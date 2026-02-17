package calendar.account;
import exceptions.CantCreateEventsException;
import exceptions.CantCreateHighPriorityEventsException;
import exceptions.InvalidPriorityException;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import calendar.event.*;

/**
 * Interface representing an Account.
 * An account has its unique identifier: Account's email (String).
 @author Clara Dias 67215 | Gabriela Silva 67286
 */
public interface Account {

    /**
     * @return Account's email.
     */
    String getEmail();

    /**
     * @return Account's type.
     */
    String getType();

    /**
     * Creates an event which the host is this account.
     * @param eventName Name of the event being created.
     * @param priority Priority of the event being created.
     * @param date Date that the event will take place.
     * @param topics List of topics that the event will be about.
     * @return An event with these specific characteristics.
     * @throws CantCreateEventsException When the host is a Guest account.
     * @throws InvalidPriorityException When the priority isn't valid.
     * @throws CantCreateHighPriorityEventsException When the host isn't a Manager account.
     */
    Event createEvent(String eventName, String priority, LocalDateTime date, List<String> topics)
            throws CantCreateEventsException, InvalidPriorityException, CantCreateHighPriorityEventsException;

    /**
     * @return Iterator of the events which the account is hosting and the ones which it was invited.
     */
    Iterator<Event> eventsIterator();

    /**
     * Checks if the account is attending an event at date 'date'.
     * @param date Date being consulted.
     * @return True if it is, false otherwise.
     */
    boolean isBusy(LocalDateTime date);

    /**
     * Checks if the account is hosting an event at date 'date'.
     * @param date Date being consulted.
     * @return True if it is, false otherwise.
     * @pre isBusy(date);
     */
    boolean isHost(LocalDateTime date);

    /**
     * Gets the event that the account is attending at date 'date'.
     * @param date Date being consulted.
     * @return The event that the account is attending.
     * @pre isBusy(date);
     */
    Event findAttendingEvent(LocalDateTime date);

    /**
     * Responds to an invitation.
     * @param event Event of the invitation.
     * @param response Response of the account.
     */
    void respondToInvitation(Event event, String response);

    void acceptInvitation(Event event);

    void rejectInvitation(Event event);

    /**
     * Rejects a list of invitations.
     * @param invitations List of invitations.
     */
    void rejectInvitations( List <Event> invitations);

    /**
     * Gets a list of invitations that the account has for a specific date
     * @param event Event that should not be considered
     * @param date Date being consulted.
     * @return List of invitations for date 'date'.
     */
     List<Event> invitationsToSameDate(LocalDateTime date, Event event);

    /**
     * Checks if account is hosting a specific event.
     * @param eventName Name of the event.
     * @param email Email of the account being consulted.
     * @return True if it is, false otherwise.
     */
    boolean isHostForThisEvent(String eventName, String email);

    /**
     * Checks if account has events: if it was invited to at least one event or if it is hosting an event.
     * @return True if it has, false otherwise.
     */
    boolean hasEvents();

    /**
     * Checks if account is invited to a specific event.
     * @param eventName Event's name.
     * @param hostEmail Host's email.
     * @return True if it is, false otherwise.
     */
    boolean isInvited(String eventName, String hostEmail);

    /**
     * Checks if account has invitations for a specific date.
     * @param date Date being consulted.
     * @return True if it has, false otherwise.
     */
    boolean hasInvitationsForThisDate(LocalDateTime date);

    /**
     * Checks if account has already responded to an invitation.
     * @param event Event of the invitation.
     * @return True if it has, false otherwise.
     */
    boolean hasRespondedToInvitation(Event event);

    /**
     * Receives an invitation.
     * Some account invited it to an event.
     * @param invitation Invitation being received.
     */
    void receiveInvitation(Invitation invitation);

    /**
     * Returns the invitation status
     * @param eventName The name of the event
     * @param hostEmail Name of the event promoter
     * @return Invitation Status of the account to the event
     */
    String getInvitationStatus(String eventName, String hostEmail);

    /**
     * Removes event from the lists of events of the account, because it was cancelled.
     * @param event Event being cancelled.
     */
    void removeEvent(Event event);

    Iterator<Event> attendingEventAtDate(LocalDateTime date, Event event);

    Iterator<Event> hostingEvent(LocalDateTime date, Event event);
}
