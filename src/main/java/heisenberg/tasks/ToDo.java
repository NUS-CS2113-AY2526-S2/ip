package heisenberg.tasks;

/**
 * Represents a simple task without any date or time constraint.
 */
public class ToDo extends Task {

    /**
     * Creates a ToDo task.
     *
     * @param description The task description.
     */
    public ToDo(String description) {
        super(description);
    }

    /**
     * Returns the string representation of this task for saving to file.
     *
     * @return A formatted string suitable for file storage.
     */
    @Override
    public String toFileFormat() {
        return "T | " + (isDone ? 1 : 0) + " | " + description;
    }

    /**
     * Returns the string representation of this task for display to the user.
     *
     * @return A formatted string for display.
     */
    @Override
    public String toString() {
        return "[T]" + super.toString();
    }
}