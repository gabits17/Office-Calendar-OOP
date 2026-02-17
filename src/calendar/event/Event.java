package calendar.event;
import calendar.account.*;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;

/**
 * Interface representing an Event.
 * An event has a unique promoter (who creates it)
 * and can have multiple accounts attending it, if invited.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public interface Event {

    /**
     * @return Promoter's account of the Event.
     */
    Account getHost();

    /**
     * @return Event's name.
     */
    String getName();

    /**
     * @return Event's priority.
     */
    boolean getPriority();

    /**
     * @return Event's date.
     */
    LocalDateTime getDate();

    /**
     * @return Event's list of topics.
     */
    List<String> getTopics();

    /**
     * @return Number of invites made.
     */
    int getInvited();

    /**
     * @return Number of acceptations.
     */
    int getAccepted();

    /**
     * @return Number of rejections.
     */
    int getRejected();

    /**
     * @return Number of unanswered invitations.
     */
    int getUnanswered();

    /**
     * @return Iterator of the accounts invited to the event.
     */
    Iterator<Account> invitationList();

    /**
     * Invites an account to the event.
     * @param invitee Account being invited.
     */
    void invite(Account invitee);

    /**
     * Checks if the priority of the event is high.
     * @return True if it is, false otherwise.
     */
    boolean isHighPriority();

    /**
     * Increments number of rejected invitations.
     */
    void incRejected();

    /**
     * Increments number of accepted invitations.
     */
    void incAccepted();

    /**
     * Decrements number of accepted invitations.
     */
    void decAccepted();

    /**
     * Rejects the invitation to the event.
     * @param account Account that is rejecting the invitation.
     */
    void rejectInvitation(Account account);

    /**
     * Accepts the invitation to the event.
     * @param account Account that is accepting the invitation.
     */
    void acceptInvitation(Account account);

    /**
     * Gets the invitation response status.
     * @param account Account that is rejecting the invitation
     * @return The invitation status of account, to the event
     */
    String getInvitationStatus(Account account);

    /**
     * Removes event from all the invitees.
     * Used when the event is canceled.
     */
    void removeInvitees();
}
