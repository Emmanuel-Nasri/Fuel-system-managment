package exception;

/**
 * Exception thrown when a fuel tank doesn't have enough fuel.
 */
public class InsufficientFuelException extends RuntimeException {

    public InsufficientFuelException(String message) {
        super(message);
    }
}
