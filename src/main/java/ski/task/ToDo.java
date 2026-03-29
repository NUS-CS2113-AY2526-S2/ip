package ski.task;

/**
 * Represents a Todo object that inherits from the Task class.
 */
public class ToDo extends Task {

    /**
     * Constructor that initializes ToDo object with the attribute 'description'.
     *
     * @param description Description of ToDo.
     */
    public ToDo(String description) {
        super(description);
    }

    /**
     * Overrides the equals() method of the Task class.
     * Checks if Object o is an instance of the ToDo class.
     *
     * @param o Object to be checked if it is an instance of the ToDO class.
     * @return True if Object o is an instance of the ToDo class, false if otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null) {
            return false;
        }

        if (!(o instanceof ToDo)) {
            return false;
        }

        return super.equals(o);
    }

    /**
     * Overrides the toString() method of the Task class.
     *
     * @return String of label and ToDo object's description with visual marking of the status.
     */
    @Override
    public String toString() {
        return "[T]" + super.toString();
    }

    /**
     * Overrides stringToFile() method of Task class.
     * Writes ToDo objects in String format into file.
     *
     * @return String format of label, ToDo object's description, and visual marking of the status.
     */
    @Override
    public String stringToFile() {
        return "T | " + super.stringToFile();
    }
}
