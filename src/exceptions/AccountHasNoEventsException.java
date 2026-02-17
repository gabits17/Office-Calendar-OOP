package exceptions;

/**
 * This exception is used when an account doesn't have
 * any invitation for an event nor is attending one.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class AccountHasNoEventsException extends Exception {
    public AccountHasNoEventsException() {
        super();
    }
}
