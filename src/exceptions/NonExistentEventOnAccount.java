package exceptions;

/**
 * This exception is used when trying to access an event that the account:
 * 1. hasn't been invited.
 * 2. isn't attending.
 * 3. isn't the promoter.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */

public class NonExistentEventOnAccount extends Exception {
    public NonExistentEventOnAccount() {
        super();
    }
}
