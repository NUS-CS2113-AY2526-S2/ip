package heisenberg.tasks;

/**
 * Represents a generic task in the Heisenberg chatbot.
 * Serves as the base class for specific task types like ToDo, Deadline, and Event.
 */
public abstract class Task {
    protected final String description;
    protected boolean isDone;

    /**
     * Creates a new Task with the specified description.
     *
     * @param description The description of the task.
     */
    public Task(String description) {
        this.description = description;
        this.isDone = false;
    }

    /**
     * Returns the status icon depending on whether the task is done.
     *
     * @return "X" if done, " " otherwise.
     */
    public String getStatusIcon() {
        return (isDone ? "X" : " ");
    }

    /**
     * Marks the task as completed.
     */
    public void markAsDone() {
        this.isDone = true;
    }

    /**
     * Marks the task as not completed.
     */
    public void unmarkAsDone() {
        this.isDone = false;
    }

    /**
     * Returns the string representation of the task for saving to file.
     *
     * @return A formatted string suitable for file storage.
     */
    public abstract String toFileFormat();

    /**
     * Returns the string representation of the task for display to the user.
     *
     * @return A formatted string for display.
     */
    @Override
    public String toString() {
        return "[" + getStatusIcon() + "] " + description;
    }
}