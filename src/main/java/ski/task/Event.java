package ski.task;

import java.util.Objects;

/**
 * Represents an Event object that inherits from the Task class.
 */
public class Event extends Task {
    protected String from;
    protected String to;

    /**
     * Constructor that initializes Event object with the attributes 'description', 'from' and 'to'.
     * @param description Description of event.
     * @param from Start timeframe entry of event.
     * @param to End timeframe entry of event.
     */
    public Event(String description, String from, String to) {
        super(description);
        this.from = from;
        this.to = to;
    }

    /**
     * Getter method for the start timeframe entry of event.
     *
     * @return Start timeframe entry of event.
     */
    public String getFrom() {
        return from;
    }

    /**
     * Setter method for the start timeframe entry of event.
     *
     * @param from Start timeframe entry of event.
     */
    public void setFrom(String from) {
        this.from = from;
    }

    /**
     * Getter method for the end timeframe entry of event.
     *
     * @return End timeframe entry of event.
     */
    public String getTo() {
        return to;
    }

    /**
     * Setter method for the end timeframe entry of event.
     *
     * @param to End timeframe entry of event.
     */
    public void setTo(String to) {
        this.to = to;
    }

    /**
     * Overrides the equals() method of the Task class.
     * Checks if Object o is an instance of the Event class.
     *
     * @param o Object to be checked if it is an instance of the Event class.
     * @return True if Object o is an instance of the Event class, false if otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null) {
            return false;
        }

        if (!(o instanceof Event other)) {
            return false;
        }

        return super.equals(other)
                && Objects.equals(this.from, other.from)
                && Objects.equals(this.to, other.to);
    }

    /**
     * Overrides the toString() method of the Task class.
     *
     * @return String of label, Event object's description and timeframe entries, with visual marking
     * of the status.
     */
    @Override
    public String toString() {
        return "[E]" + super.toString() + " (from: " + from + ", to: " + to + ")";
    }

    /**
     * Overrides stringToFile() method of Task class.
     * Writes Event objects in String format into file.
     *
     * @return String format of label, Event object's description and timeframe entries, and visual marking
     * of the status.
     */
    @Override
    public String stringToFile() {
        return "E | " + super.stringToFile() + " | " + from + " | " + to;
    }
}
