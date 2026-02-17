package exceptions;

/**
 * This exception is used when trying to invite a staff account
 * to a high priority event that is already attending another
 * event of high priority at that specific date.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class StaffAlreadyAttendingHighPriorityException extends Exception {
    public StaffAlreadyAttendingHighPriorityException() {
        super();
    }
}
