package speed.task;

/**
 * Represents a generic task with a description and completion status.
 */
public abstract class Task {

    /** Description of the task. */
    private String description;

    /** Completion status of the task. */
    private boolean isDone;

    /**
     * Creates a task with the specified description.
     *
     * @param description Description of the task.
     */
    public Task(String description) {
        this.description = description;
        this.isDone = false;
    }

    /**
     * Returns a string representation of the task for display.
     *
     * @return Formatted string showing completion status and description.
     */
    public String displayString() {
        return "[" + (isDone ? "X" : " ") + "] " + description; // mark done task with X
    }

    /**
     * Gets the description of the task.
     *
     * @return The task description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks if the task is marked as done.
     *
     * @return true if the task is completed, false otherwise.
     */
    public boolean isDone() {
        return isDone;
    }

    /**
     * Marks this task as completed.
     */
    public void markAsDone() {
        this.isDone = true;
    }

    /**
     * Marks this task as not completed.
     */
    public void markAsNotDone() {
        this.isDone = false;
    }
}