package calendar.event;
import calendar.account.*;
import constants.Response;

public class InvitationClass implements Invitation {
    private final Account invitee;
    private final Event event;
    private String status;

    public InvitationClass(Account invitee, Event event) {
        this.invitee = invitee;
        this.event = event;
        this.status = Response.NO_ANSWER.name();
    }


    @Override
    public Account getInvitee() {
        return invitee;
    }

    @Override
    public Event getEvent() {
        return event;
    }

    @Override
    public String getStatus() {
        return status;
    }

    @Override
    public void setStatusAccepted() {
        this.status = Response.ACCEPT.name();
        event.incAccepted();
    }

    @Override
    public void setStatusRejected() {
        this.status = Response.REJECT.name();
        event.incRejected();
    }
}
