package seedu.luke.exception;

/**
 * Represents an application-specific exception used by Luke.
 * Thrown when invalid user input or application errors occur.
 */
public class LukeException extends Exception {

    /**
     * Creates a LukeException with the specified error message.
     *
     * @param message Description of the error.
     */
    public LukeException(String message) {
        super(message);
    }
}
