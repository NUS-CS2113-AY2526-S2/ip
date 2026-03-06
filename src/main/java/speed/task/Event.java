package speed.task;

/**
 * Represents a task that occurs during a specific time period.
 */
public class Event extends Task {
    private final String startTime;
    private final String endTime;

    /**
     * Creates an event task with the specified description, start time, and end time.
     *
     * @param description Description of the event task.
     * @param startTime The start time of the event.
     * @param endTime The end time of the event.
     */
    public Event(String description, String startTime, String endTime) {
        super(description);
        this.startTime = startTime;
        this.endTime = endTime;
    }

    /**
     * Gets the start time of this event.
     *
     * @return The start time.
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * Gets the end time of this event.
     *
     * @return The end time.
     */
    public String getEndTime() {
        return endTime;
    }

    /**
     * Returns a string representation of the event task for display.
     *
     * @return Formatted string with [E] tag and time period information.
     */
    @Override
    public String displayString() {
        return "[E] " + super.displayString() + " (from: " + startTime + " to: " + endTime + ")";
    }
}
