package calendar.event;
import calendar.account.*;
import constants.EventPriority;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EventClass implements Event {
    /**
     * Account that created this event.
     */
    private final Account host;
    /**
     * Name of the event.
     */
    private final String name;
    /**
     * Priority of the event.
     */
    private boolean priority;
    /**
     * Date of the event.
     */
    private final LocalDateTime date;
    /**
     * List of topics of this event.
     */
    private final List<String> topics;
    /**
     * Number of invitations made.
     * Number of accepted invitations.
     * Number of rejected invitations.
     */
    private int acceptedCount, rejectedCount;
    /**
     * List of invitations for this event.
     */
    private final List<Invitation> invitees;

    /**
     * Constructor of an Event.
     * @param host Creator of the Event.
     * @param name Name of the Event.
     * @param priority Priority of the Event.
     * @param date Date and Hour of the Event.
     * @param topics List of topics of the Event.
     */
    public EventClass(Account host, String name, String priority, LocalDateTime date, List<String> topics) {
        this.host = host;
        this.name = name;
        this.date = date;
        this.topics = topics;
        this.invitees = new ArrayList<>();
        setEventCreation();
        setPriority(priority);
    }

    /**
     * Sets the event creation.
     * The promoter account is automatically seen as
     * an invitee that has accepted the invitation.
     */
    private void setEventCreation() {
        invitees.add(new InvitationClass(host,this));
        acceptedCount = 0;
        rejectedCount = 0;
    }

    /**
     * Sets priority.
     * @param priority Priority given by the user.
     */
    private void setPriority(String priority) {
        this.priority = EventPriority.HIGH.name().equalsIgnoreCase(priority);
    }

    @Override
    public Account getHost() {
        return host;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean getPriority() {
        return priority;
    }

    @Override
    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public List<String> getTopics() {
        return topics;
    }

    @Override
    public int getInvited() {
        return invitees.size();
    }

    @Override
    public int getAccepted() {
        return acceptedCount;
    }

    @Override
    public int getRejected() {
        return rejectedCount;
    }

    @Override
    public int getUnanswered() {
        return getInvited() - acceptedCount - rejectedCount;
    }

    @Override
    public Iterator<Account> invitationList() {
        Iterator<Invitation> it = invitees.iterator();
        List<Account> accs = new ArrayList<>();
        while(it.hasNext()) {
            Invitation i = it.next();
            accs.add(i.getInvitee());
        }
        return accs.iterator();
    }

    @Override
    public void invite(Account invitee) {
        Invitation inv = new InvitationClass(invitee,this);
        addInvitation(inv);
        invitee.receiveInvitation(inv);
    }

    @Override
    public boolean isHighPriority() {
        return priority;
    }

    @Override
    public void incRejected() {
        rejectedCount++;
    }

    @Override
    public void incAccepted() {
        acceptedCount++;
    }

    @Override
    public void decAccepted() {
        acceptedCount--;
    }

    @Override
   public void rejectInvitation(Account account) {
        Invitation inv = findInvitation(account);
        inv.setStatusRejected();
    }

    @Override
    public void acceptInvitation(Account account) {
        Invitation inv = findInvitation(account);
        inv.setStatusAccepted();
    }

    @Override
    public String getInvitationStatus(Account account) {
        Invitation inv = findInvitation(account);
       return inv.getStatus().toLowerCase();
    }

    @Override
    public void removeInvitees() {
        for(int i = 0; i < invitees.size(); i++) {
            invitees.get(i).getInvitee().removeEvent(this);
            invitees.remove(i);
        }
    }

    public boolean equals(Object o) {
        if(o == this)
            return true;
        if(o == null)
            return false;
        Event ot = (Event) o;
        return ot.getHost().equals(this.host) && ot.getName().equals(this.name);
    }

    /********************* PRIVATE METHODS ****************************/

    /**
     * Adds an invitation to the event.
     * It means an account was invited.
     * @param invitation Invitation being added.
     */
    private void addInvitation(Invitation invitation) {
        invitees.add(invitation);
    }

    /**
     * Gets invitation by the account that was invited.
     * @param account Account being invited.
     * @return The invitation if found, null otherwise.
     */
    private Invitation findInvitation(Account account) {
        for (Invitation i : invitees)
            if (i.getInvitee().equals(account))
                return i;
        return null;
    }


}
