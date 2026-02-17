package exceptions;

/**
 * This exception is used when an account is trying to create an event
 * that has the same name as another event that the account is hosting.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class EventAlreadyExistsInAccount extends Exception {
    public EventAlreadyExistsInAccount() {
        super();
    }
}
