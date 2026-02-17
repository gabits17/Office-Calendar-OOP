package exceptions;

/**
 * This exception is used when trying to create a new event
 * at the same time that the promoter is attending another event.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class AccountIsBusyException extends Exception {
    public AccountIsBusyException() {
        super();
    }
}
