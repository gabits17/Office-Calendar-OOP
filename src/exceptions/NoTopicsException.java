package exceptions;

/**
 * This exception is used when trying to find events with
 * specific topics and there are none.
 * @author Clara Dias 67215 | Gabriela Silva 67286
 */
public class NoTopicsException extends Exception {
    public NoTopicsException() {
        super();
    }
}
