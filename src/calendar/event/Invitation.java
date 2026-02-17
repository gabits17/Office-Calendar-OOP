package calendar.event;
import calendar.account.*;
/**
 * Interface representing an invitation.
 * An invitation is an easy way to control the invitations that the accounts
 * do to others accounts in the system.
 * It is defined by the event and the account that is being invited.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public interface Invitation {

    /**
     * @return Invitee account of the invitation.
     */
    Account getInvitee();

    /**
     * @return Event of the invitation.
     */
    Event getEvent();

    /**
     * @return Response Status from the invitee.
     */
    String getStatus();

    /**
     * Sets status to accepted.
     */
    void setStatusAccepted();

    /**
     * Sets status to rejected.
     */
    void setStatusRejected();
}
