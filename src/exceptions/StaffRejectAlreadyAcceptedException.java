package exceptions;

/**
 * This exception is used when a staff account automatically
 * accepts a high priority event invitation and rejects an
 * already accepted invitation for an event that will take
 * place at the same date as the high priority one.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class StaffRejectAlreadyAcceptedException extends Exception {
    public StaffRejectAlreadyAcceptedException(String invitee, String otherHost, String eventName) {
        super(acceptationMessage(invitee) + eventName + " promoted by " + otherHost + " was rejected.");
    }

    private static String acceptationMessage(String invitee) {
        return invitee + " accepted the invitation.\n";
    }
}

