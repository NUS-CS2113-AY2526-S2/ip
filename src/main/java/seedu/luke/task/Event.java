package seedu.luke.task;

public class Event extends Task {
    private final String from;
    private final String to;

    /**
     * Creates an event task with a description and a time range.
     *
     * @param description Task description.
     * @param from        Start time information (as provided by the user).
     * @param to          End time information (as provided by the user).
     */
    public Event(String description, String from, String to) {
        super(description);
        this.from = from;
        this.to = to;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    /**
     * Returns the UI string for an event task, including its time range.
     *
     * @return Formatted event string.
     */
    @Override
    public String toString() {
        return "[E]" + super.toString() + " (from: " + from + " to: " + to + ")";
    }
}
