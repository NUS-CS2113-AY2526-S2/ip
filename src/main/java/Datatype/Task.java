package Datatype;

/**
 * Represents a generic task with a description and completion status.
 * A Task serves as the base class for different task types such as
 * Todo, Deadline, and Event.
 * Each task stores a textual description and whether it has been completed.
 * The class provides common behaviour such as marking and unmarking tasks,
 * retrieving the completion status icon, and formatting the task for display
 * or file storage.
 */

public class Task {
    protected String description;
    protected Boolean isDone;

    /**
     * Creates a Task with the given description.
     * The task is initially marked as not completed.
     *
     * @param description Description of the task.
     */

    public Task(String description) {
        this.description = description;
        this.isDone = false;
    }

    /**
     * Returns the description of the task.
     *
     * @return Description text of the task.
     */

    public String getDescription() {
        return this.description;
    }

    /**
     * Marks the task as completed.
     * If the task is already marked as completed, a message is shown
     * indicating no change in state.
     */

    public void markAsDone() {
        if (this.isDone){
            System.out.println("This flower has already bloomed!");
        }
        else {
            System.out.println(this.description + " has been marked!");
            this.isDone = true;
        }
    }

    /**
     * Marks the task as not completed.
     * If the task is already unmarked, a message is shown indicating
     * the task remains incomplete.
     */

    public void unmarkAsDone() {
        if (this.isDone){
            this.isDone = false;
            System.out.println(this.description + " has been unmarked!");
            System.out.println("One less flower in your garden...");
        }
        else {
            System.out.println("Your lack of progress... has already been noted.");
        }
    }

    /**
     * Returns the status icon representing completion state.
     *
     * @return "x" if the task is completed, otherwise a blank space.
     */

    public String getStatusIcon() {
        return (isDone ? "x" : " ");
    }

    public String toFileFormat() {
        return "";
    }

    /**
     * Returns a formatted string representation of the task.
     * Includes the completion status icon followed by the description.
     *
     * @return Formatted string showing task status and description.
     */

    @Override
    public String toString(){
        return "[" + this.getStatusIcon() + "] " + description;
    }
}
