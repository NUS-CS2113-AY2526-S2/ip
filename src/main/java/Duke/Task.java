package Duke;

/**
 * Represents a generic task with a description
 * and completion status.
 *
 * This class serves as the base class for
 * specific task types such as Todo, Deadline,
 * and Event.
 */
public class Task {
    protected String description;
    protected boolean isDone;


    public Task(String description) {
        this.description = description;
        this.isDone = false;
    }

    /**
     * Converts the task into a format suitable for
     * saving into the storage file.
     *
     * @return formatted string representing the task
     */
    public String toFileFormat() {
        String status = isDone ? "1" : "0";
        return "T | " + status + " | " + description;
    }

    /**
     * Returns the status icon representing whether
     * the task is completed.
     *
     * @return "X" if the task is done, otherwise " "
     */
    public String getStatusIcon() {
        return (isDone ? "X" : " ");
    }

    /**
     * Updates the completion status of the task.
     *
     * @param done true if the task is completed, false otherwise
     */
    public void setDone(boolean done) {
        isDone = done;
    }

    @Override
    public String toString() {
        return "[" + getStatusIcon() + "] " + description;
    }
}
