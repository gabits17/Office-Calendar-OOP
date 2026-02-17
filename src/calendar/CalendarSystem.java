package calendar;
import exceptions.*;
import java.time.LocalDateTime;
import java.util.*;
import calendar.account.*;
import calendar.event.*;

/**
 * Interface representing the Calendar System.
 * The Calendar System has registered accounts of different types and events scheduled.
 * It can deal with all the operations and functionalities of the program.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */

public interface CalendarSystem {

    /**
     * Registers an account to the system.
     * @param email Email of the account being registered.
     * @param type Type of the account being registered.
     * @throws AccountAlreadyExists When the account already exists.
     * @throws InvalidTypeException When type is invalid.
     */
    void registerAccount(String email, String type) throws AccountAlreadyExists, InvalidTypeException;

    /**
     * Iterator of the registered account of the system.
     * @return System accounts' iterator.
     * @throws NoAccountsRegisteredException When there isn't any account registered in the system.
     */
    Iterator<Account> accountsIterator() throws NoAccountsRegisteredException;

    /**
     * Creates an event whose host is the account registered with 'hostEmail'.
     * @param hostEmail Host's email.
     * @param eventName Name of the event being created.
     * @param priority Event's priority.
     * @param date Date of the event.
     * @param topics List of topics of the event.
     * @throws NonExistentAccountException When email isn't associated with any registered account.
     * @throws InvalidPriorityException When the priority is invalid.
     * @throws CantCreateEventsException When a Guest account tries to create any event.
     * @throws CantCreateHighPriorityEventsException When a Staff account tries to create a high priority event.
     * @throws EventAlreadyExistsInAccount When the event already exists in the account.
     * @throws AccountIsBusyException When the account is already attending another event at the same date.
     */
    void createEvent(String hostEmail, String eventName, String priority, LocalDateTime date, List<String> topics)
            throws NonExistentAccountException, InvalidPriorityException, CantCreateEventsException,
            CantCreateHighPriorityEventsException, EventAlreadyExistsInAccount, AccountIsBusyException;

    /**
     * Events iterator of the account registered with 'email'.
     * @param email Account's email.
     * @return Iterator of events, ordered by insertion.
     * @throws NonExistentAccountException When email isn't associated with any registered account.
     * @throws AccountHasNoEventsException When the account doesn't have any event.
     */
    Iterator<Event> eventsOnAccountIterator(String email) throws NonExistentAccountException,
            AccountHasNoEventsException;

    /**
     * Invites an account to an event.
     * @param inviteeEmail Email of the invited account.
     * @param hostEmail Email of the event's host.
     * @param eventName Name of the event.
     * @throws StaffAcceptsInviteException When the invitee is a Staff account and the event has high priority.
     * @throws StaffRejectAlreadyAcceptedException When the Staff account automatically accepts an invitation to a high
     * priority event and has to reject an already accepted invitation for the same date.
     * @throws StaffAcceptsAndCancelsEventException When the Staff account automatically accepts an invitation to a high
     * priority event and has to cancel an event whose is the host for the same date.
     * @throws NonExistentAccountException When inviteeEmail or hostEmail isn't associated with any registered account.
     * @throws AlreadyInvitedException When the invitee account was already invited to that event.
     * @throws AlreadyAttendingAnotherEventException When the invitee is already attending another event at that date.
     * @throws StaffAlreadyAttendingHighPriorityException When the Staff account is already attending another event of
     * high priority at the same date of the event of the invitation.
     * @throws StaffAcceptsAndRejectsInvitationsException When the Staff account automatically accepts an invitation to
     * a high priority event and has to reject every other invitation for the same date.
     * @throws NonExistentEventOnAccount When the host account isn't the host of the event called 'eventName'.
     */
    void inviteToEvent(String inviteeEmail, String hostEmail, String eventName) throws StaffAcceptsInviteException,
            StaffRejectAlreadyAcceptedException, StaffAcceptsAndCancelsEventException, NonExistentAccountException,
            AlreadyInvitedException, AlreadyAttendingAnotherEventException, StaffAlreadyAttendingHighPriorityException,
            StaffAcceptsAndRejectsInvitationsException, NonExistentEventOnAccount;

    /**
     * Responds whether the invitee accepts or rejects the invitation.
     * @param inviteeEmail Email of the invited account.
     * @param hostEmail Email of the event's host.
     * @param eventName Name of the event.
     * @param response Response for the invitation.
     * @throws NonExistentAccountException When inviteeEmail or hostEmail isn't associated with any registered account.
     * @throws NonExistentEventOnAccount When the host account isn't the host of the event called 'eventName'.
     * @throws AlreadyRespondedException When the invitee has already responded to the invitation.
     * @throws InvalidResponseException When the response isn't valid.
     * @throws NotOnTheInvitationListException When the invitee isn't invited to the event.
     * @throws AccountAcceptsAndRejectsInvitationsException When the invitee responds 'accept' to the invitation and
     * rejects other invitations for the same date that the invitee has.
     */
    void respondToInvitation(String inviteeEmail, String hostEmail, String eventName, String response)
            throws NonExistentAccountException, NonExistentEventOnAccount,
            AlreadyRespondedException, InvalidResponseException, NotOnTheInvitationListException,
            AccountAcceptsAndRejectsInvitationsException;

    /**
     * Accounts iterator of the invitees of an event.
     * @param hostEmail Email of the event's host.
     * @param eventName Name of the event.
     * @return Iterator of all the accounts invited to the event.
     * @throws NonExistentAccountException When hostEmail isn't associated with any registered account.
     * @throws NonExistentEventOnAccount When the host account isn't the host of the event called 'eventName'.
     */
    Iterator<Account> eventInvitationsStatus(String hostEmail, String eventName)
            throws NonExistentAccountException, NonExistentEventOnAccount;

    /**
     * Iterator of the events of the system that have at least one topic of 'topics'.
     * @param topics List of given topics.
     * @return List of events sorted by number of topics in common with 'topics'.
     * @throws NoTopicsException When there isn't any event that has a topic that matches one at 'topics'.
     */
    Iterator<Event> sortedEventListByTopic(List<String> topics) throws NoTopicsException;

    /**
     * Gets the date of a specific event.
     * @param eventName Name of the event.
     * @param hostEmail Host's email.
     * @return The event date.
     */
    LocalDateTime getEventDate(String eventName,String hostEmail);

    /**
     * Iterator of events to which the account invitee was invited to that occurs at the same
     * time as the invitation it is receiving.
     * @param inviteeEmail Email of the invited account.
     * @param hostEmail Host of the event which the invited account is being invited.
     * @param eventName Name of the event of the invitation.
     * @return Iterator of events that occur at the same time that the account was invited to.
     */
    Iterator<Event> sameDateInvitations(String inviteeEmail, String hostEmail, String eventName);

    /**
     * Iterator of strings - emails that aren't registered in the system.
     * @param email1 First given email.
     * @param email2 Second given email.
     * @return Iterator of nonexistent emails.
     */
    Iterator<String> nonExistentAccounts(String email1, String email2);
}
