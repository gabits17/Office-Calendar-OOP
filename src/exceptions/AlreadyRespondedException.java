package exceptions;

/**
 * This exception is used when trying to respond to an invitation
 * that the account has already responded.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class AlreadyRespondedException extends Exception {
    public AlreadyRespondedException() {
        super();
    }
}
