package ski.task;

import java.util.Objects;

/**
 * Represents a task with task description and status as attributes.
 */
public class Task {
    protected String description;
    protected boolean isDone;

    /**
     * Constructor that initializes Task object with the attribute 'description'.
     * @param description Description of task.
     */
    public Task(String description) {
        this.description = description;
        isDone = false;
    }

    /**
     * Getter method for task description.
     *
     * @return Description of task.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Getter method for task status.
     *
     * @return Status of task.
     */
    public boolean isDone() {
        return isDone;
    }

    /**
     * Setter method of task status.
     *
     * @param done Status to update task to.
     */
    public void setDone(boolean done) {
        isDone = done;
    }

    /**
     * Visually mark tasks as done or not done in the tasks list according to the respective status.
     *
     * @return '/' or ' ' to visually mark tasks in list to show users.
     */
    public String getStatusIcon() {
        if (isDone) {
            return "/";
        } else {
            return " ";
        }
    }

    /**
     * Overrides the equals() method of the Object class.
     * Checks if Object o is an instance of the Task class.
     *
     * @param o Object to be checked if it is an instance of the Task class.
     * @return True if Object o is an instance of the Task class, false if otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null) {
            return false;
        }

        if (!(o instanceof Task other)) {
            return false;
        }

        return Objects.equals(this.description, other.description);
    }

    /**
     * Overrides the toString() method of the Object class.
     *
     * @return String format of a Task object's description with visual marking of the status.
     */
    @Override
    public String toString() {
        return "[" + getStatusIcon() + "] " + description;
    }

    /**
     * Writes Task objects in String format into file.
     *
     * @return String format of Task object's description and visual marking of the status.
     */
    public String stringToFile() {
        return getStatusIcon() + " | " + description;
    }
}