package exceptions;

/**
 * This exception is used when trying to list the accounts
 * of the Calendar System, and it is empty.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class NoAccountsRegisteredException extends Exception {
    public NoAccountsRegisteredException() {
        super();
    }
}
