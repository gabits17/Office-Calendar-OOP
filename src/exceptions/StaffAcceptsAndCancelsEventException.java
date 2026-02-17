package exceptions;

/**
 This exception is used when a staff account is invited to
 * a high priority event and automatically accepts it, cancelling
 * the event that was going to take place at the same time and
 * that the same staff account was hosting it.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class StaffAcceptsAndCancelsEventException extends Exception {
    public StaffAcceptsAndCancelsEventException(String event, String staffAcc) {
        super(acceptAndCancelMsg(event,staffAcc));
    }

    private static String acceptAndCancelMsg(String event, String staffAcc) {
        String acceptation = "%s accepted the invitation.\n";
        String cancel = "%s promoted by %s was removed.";

        return String.format(acceptation, staffAcc) +
                String.format(cancel, event, staffAcc);
    }
}
