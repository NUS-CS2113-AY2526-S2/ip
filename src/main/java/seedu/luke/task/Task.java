package seedu.luke.task;

/**
 * Represents a generic task with a description and completion status.
 * Serves as the parent class for specific task types such as Todo,
 * Deadline, and Event.
 */
public class Task {

    /**
     * Description of the task.
     */
    private final String description;

    /**
     * Indicates whether the task has been completed.
     */
    private boolean isDone;

    /**
     * Creates a task with the given description.
     *
     * @param description Description of the task.
     */
    public Task(String description) {
        this.description = description;
    }

    /**
     * Returns the task description.
     *
     * @return Task description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns whether the task has been completed.
     *
     * @return True if task is marked done, false otherwise.
     */
    public boolean isDone() {
        return isDone;
    }

    /**
     * Marks this task as completed.
     */
    public void markDone() {
        isDone = true;
    }

    /**
     * Marks this task as not completed.
     */
    public void unmarkDone() {
        isDone = false;
    }

    /**
     * Checks whether the task description contains a given keyword.
     *
     * @param keyword Keyword to search for.
     * @return True if the description contains the keyword.
     */
    public boolean contains(String keyword) {
        return description.contains(keyword);
    }

    /**
     * Returns the string representation used in the UI, including the done status.
     *
     * @return Formatted task string.
     */
    @Override
    public String toString() {
        if (isDone) {
            return "[X] " + description;
        } else {
            return "[ ] " + description;
        }
    }
}
