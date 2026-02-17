package calendar.account;

import calendar.event.*;
import exceptions.CantCreateHighPriorityEventsException;

import java.time.LocalDateTime;
import java.util.List;

public abstract class AbstractPremiumAccount extends AbstractAccount implements Account {
    public AbstractPremiumAccount(String email) {
        super(email);
    }

    @Override
    public Event createEvent(String eventName, String priority, LocalDateTime date, List<String> topics)
            throws CantCreateHighPriorityEventsException {
        if(!isValidPriority(priority)) throw new CantCreateHighPriorityEventsException();

        Event event = new EventClass(this,eventName,priority,date,topics);
        if(hasInvitationsForThisDate(date))
            rejectInvitations(invitationsToSameDate(date,event));


        addEventToAccount(event);
        event.acceptInvitation(this);

        return event;
    }

    /**
     * Adds the created event by this account to the account.
     * @param event Event being scheduled.
     */
    private void addEventToAccount(Event event) {
        super.attendingEvents.put(event.getDate(), event);
        super.invitedEvents.add(event);
    }

    /**
     * Checks if priority is valid for the type of the account.
     * @param priority Priority.
     * @return True if it is, false otherwise.
     */
    protected abstract boolean isValidPriority(String priority);


}
