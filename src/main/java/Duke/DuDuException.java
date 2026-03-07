package Duke;

/**
 * Custom exception used to handle invalid commands
 * or application-specific errors.
 */
public class DuDuException extends RuntimeException {
    public DuDuException(String message) {
        super(message);
    }
}
