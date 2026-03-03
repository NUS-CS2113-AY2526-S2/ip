package speed.exception;

/**
 * Represents exceptions specific to the Speed application.
 * Used to signal errors during command parsing and execution.
 */
public class SpeedException extends Exception {

    /**
     * Creates a SpeedException with the specified error message.
     *
     * @param message The error message describing what went wrong.
     */
    public SpeedException(String message) {
        super(message);
    }
}
