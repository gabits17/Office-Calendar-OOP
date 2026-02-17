package exceptions;

/**
 * This exception is used when the given email isn't associated
 * with any of the accounts registered in the calendar system.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class NonExistentAccountException extends Exception {
    public NonExistentAccountException() {
        super();
    }
}
