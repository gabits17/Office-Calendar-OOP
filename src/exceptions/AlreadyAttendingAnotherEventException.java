package exceptions;

/**
 * This exception is used when trying to invite an account
 * while it is already attending another event at the same time.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class AlreadyAttendingAnotherEventException extends Exception {
    public AlreadyAttendingAnotherEventException() {
        super();
    }
}
