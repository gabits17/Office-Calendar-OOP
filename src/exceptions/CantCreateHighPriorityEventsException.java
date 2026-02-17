package exceptions;

/**
 * This exception is used when trying to create a
 * new event and the host's account isn't a Manager account.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class CantCreateHighPriorityEventsException extends Exception {
    public CantCreateHighPriorityEventsException() {
        super();
    }
}
