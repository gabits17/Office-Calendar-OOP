package calendar.account;

import constants.EventPriority;
import calendar.event.*;
import java.time.LocalDateTime;

public class StaffAccount extends AbstractPremiumAccount implements Staff {
    public StaffAccount(String email) {
        super(email);
    }

    @Override
    protected boolean isValidPriority(String priority) {
        return priority.equals(EventPriority.MID.name().toLowerCase());
    }

    @Override
    public String getType() {
        return STAFF;
    }

    @Override
    public boolean isAttendingPriorityEventAtDate(LocalDateTime date) {
        for (Event e : attendingEvents.values())
            if (e.getDate().equals(date) && e.isHighPriority())
                return true;
        return false;
    }

    @Override
    public void cancelEvent(Event event) {
        event.removeInvitees();
        super.attendingEvents.remove(event.getDate());
        super.invitedEvents.remove(event);
    }
}
