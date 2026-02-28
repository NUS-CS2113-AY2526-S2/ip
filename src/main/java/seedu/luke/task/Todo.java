package seedu.luke.task;

public class Todo extends Task {

    /**
     * Creates a todo task with the given description.
     *
     * @param description Task description.
     */
    public Todo(String description) {
        super(description);
    }

    /**
     * Returns the UI string for a todo task.
     *
     * @return Formatted todo string.
     */
    @Override
    public String toString() {
        return "[T]" + super.toString();
    }
}
