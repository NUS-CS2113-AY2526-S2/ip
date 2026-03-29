package ski.task;

import java.util.Objects;

/**
 * Represents a Deadline object that inherits from the Task class.
 */
public class Deadline extends Task {
    protected String by;

    /**
     * Constructor that initializes Deadline object with the attributes 'description' and 'by'.
     *
     * @param description Description of deadline.
     * @param by Deadline timing entry of deadline.
     */
    public Deadline(String description, String by) {
        super(description);
        this.by = by;
    }

    /**
     * Overrides the equals() method of the Task class.
     * Checks if Object o is an instance of the Deadline class.
     *
     * @param o Object to be checked if it is an instance of the Deadline class.
     * @return True if Object o is an instance of the Deadline class, false if otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null) {
            return false;
        }

        if (!(o instanceof Deadline other)) {
            return false;
        }

        return super.equals(other) && Objects.equals(this.by, other.by);
    }

    /**
     * Overrides the toString() method of the Task class.
     *
     * @return String of label, Deadline object's description and deadline entry, with visual marking
     * of the status.
     */
    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + by + ")";
    }

    /**
     * Overrides stringToFile() method of Task class.
     * Writes Deadline objects in String format into file.
     *
     * @return String format of label, Deadline object's description and deadline entry, and visual marking
     * of the status.
     */
    @Override
    public String stringToFile() {
        return "D | " + super.stringToFile() + " | " + by;
    }
}
