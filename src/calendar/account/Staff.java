package calendar.account;
import calendar.event.*;
import java.time.LocalDateTime;

/**
 * Interface representing a Staff Account.
 * Staff accounts can create mid-priority events and
 * automatically accepts high-priority events' invitations.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public interface Staff extends Account {
    String STAFF = "staff";

    /**
     * Cancels event because staff accepted an invitation for a high priority
     * event that occurs at the same time of an event that the staff was hosting.
     * @param event Event being cancelled.
     * @pre !isAttendingPriorityEventAtDate(event.getDate());
     */
    void cancelEvent(Event event);

    /**
     * Checks if the account is attending a high priority event at date 'date'.
     * @param date Date being consulted.
     * @return True if it is, false otherwise.
     * @pre super.isBusy(date);
     */
    boolean isAttendingPriorityEventAtDate(LocalDateTime date);
}
