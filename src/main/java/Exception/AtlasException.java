package Exception;

/**
 * Represents exceptions specific to the Deo chatbot application.
 */

public class AtlasException extends Exception {

    /**
     * Constructs a AtlasException with the given error message.
     *
     * @param message The error message.
     */

    public AtlasException(String message) {
        super(message);
    }
}