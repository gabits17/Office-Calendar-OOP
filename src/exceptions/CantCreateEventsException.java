package exceptions;

/**
 * This exception is used when trying to create a
 * new event and the host's account is a Guest account.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class CantCreateEventsException extends Exception {
    public CantCreateEventsException() {
        super();
    }
}
