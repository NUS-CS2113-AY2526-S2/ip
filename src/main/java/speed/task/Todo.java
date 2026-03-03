package speed.task;

/**
 * Represents a to-do task without any date or time constraints.
 */
public class Todo extends Task {

    /**
     * Creates a to-do task with the specified description.
     *
     * @param description Description of the to-do task.
     */
    public Todo(String description) {
        super(description);
    }

    /**
     * Returns a string representation of the to-do task for display.
     *
     * @return Formatted string with [T] tag.
     */
    @Override
    public String displayString() {
        return "[T] " + super.displayString();
    }
}
