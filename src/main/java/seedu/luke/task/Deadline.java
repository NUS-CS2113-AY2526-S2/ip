package seedu.luke.task;

public class Deadline extends Task {
    private final String by;

    /**
     * Creates a deadline task with a description and a due time.
     *
     * @param description Task description.
     * @param by          Due time information (as provided by the user).
     */
    public Deadline(String description, String by) {
        super(description);
        this.by = by;
    }

    public String getBy() {
        return by;
    }


    /**
     * Returns the UI string for a deadline task, including its due time.
     *
     * @return Formatted deadline string.
     */
    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + by + ")";
    }
}
