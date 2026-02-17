package exceptions;

/**
 * This exception is used when trying to invite an account
 * that has already been invited to the same event.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class AlreadyInvitedException extends Exception {
    public AlreadyInvitedException() {
        super();
    }
}
