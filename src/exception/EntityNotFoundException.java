package exception;

/**
 * Exception thrown when a requested entity is not found in the repository.
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
