package seedu.luke.task;

import java.time.LocalDateTime;

import seedu.luke.parser.DateTimeUtil;

/**
 * Represents a task that must be completed before a specific deadline.
 * A Deadline task contains a description and a due date-time.
 */
public class Deadline extends Task {

    /**
     * Date and time by which the task should be completed.
     */
    private final LocalDateTime by;

    /**
     * Creates a Deadline task.
     *
     * @param description Description of the task.
     * @param by          Deadline date and time.
     */
    public Deadline(String description, LocalDateTime by) {
        super(description);
        this.by = by;
    }

    /**
     * Returns the deadline date-time.
     *
     * @return Deadline as LocalDateTime.
     */
    public LocalDateTime getBy() {
        return by;
    }

    /**
     * Returns the deadline formatted for file storage.
     *
     * @return Deadline formatted as storage string.
     */
    public String getByForStorage() {
        return DateTimeUtil.formatForStorage(by);
    }

    /**
     * Returns the string representation of the deadline task
     * formatted for display in the UI.
     *
     * @return Formatted deadline task string.
     */
    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + DateTimeUtil.formatForUi(by) + ")";
    }
}
