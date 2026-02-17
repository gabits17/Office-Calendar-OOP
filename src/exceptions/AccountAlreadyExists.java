package exceptions;

/**
 * This exception is used when registering a new account
 * with an email that's already in a registered account.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class AccountAlreadyExists extends Exception {
    public AccountAlreadyExists() {
        super();
    }
}
