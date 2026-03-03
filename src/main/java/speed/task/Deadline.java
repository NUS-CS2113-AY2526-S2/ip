package speed.task;

/**
 * Represents a task that must be completed by a specific deadline.
 */
public class Deadline extends Task {
     private final String deadlineTime;

    /**
     * Creates a deadline task with the specified description and deadline.
     *
     * @param description Description of the deadline task.
     * @param deadlineTime The deadline by which the task must be completed.
     */
    public Deadline(String description, String deadlineTime) {
        super(description);
        this.deadlineTime = deadlineTime;
    }

    /**
     * Gets the deadline time of this task.
     *
     * @return The deadline time.
     */
    public String getDeadlineTime() {
        return deadlineTime;
    }

    /**
     * Returns a string representation of the deadline task for display.
     *
     * @return Formatted string with [D] tag and deadline information.
     */
    @Override
    public String displayString() {
        return "[D] " + super.displayString() + " (by: " + deadlineTime + ")";
    }
}

