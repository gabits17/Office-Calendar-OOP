package exceptions;
import java.util.List;
import calendar.*;
/**
 * This exception is used when an account accepts an invitation
 * for a specific date and every other invitation for that date
 * is rejected.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class AccountAcceptsAndRejectsInvitationsException extends Exception {
    public AccountAcceptsAndRejectsInvitationsException() {
        super();
    }
}
