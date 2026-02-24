package seedu.luke.task;

import java.time.LocalDateTime;

import seedu.luke.parser.DateTimeUtil;

/**
 * Represents an event task that occurs over a specific time period.
 * An Event contains a description, a start date-time, and an end date-time.
 */
public class Event extends Task {

    /**
     * Start date and time of the event.
     */
    private final LocalDateTime from;

    /**
     * End date and time of the event.
     */
    private final LocalDateTime to;

    /**
     * Creates an Event task.
     *
     * @param description Description of the event.
     * @param from        Start date and time.
     * @param to          End date and time.
     */
    public Event(String description, LocalDateTime from, LocalDateTime to) {
        super(description);
        this.from = from;
        this.to = to;
    }

    /**
     * Returns the starting date and time of the event.
     *
     * @return Event start time.
     */
    public LocalDateTime getFrom() {
        return from;
    }

    /**
     * Returns the ending date and time of the event.
     *
     * @return Event end time.
     */
    public LocalDateTime getTo() {
        return to;
    }

    /**
     * Returns the start time formatted for file storage.
     *
     * @return Formatted start time string.
     */
    public String getFromForStorage() {
        return DateTimeUtil.formatForStorage(from);
    }

    /**
     * Returns the end time formatted for file storage.
     *
     * @return Formatted end time string.
     */
    public String getToForStorage() {
        return DateTimeUtil.formatForStorage(to);
    }

    /**
     * Returns the string representation of the event formatted for UI display.
     *
     * @return Formatted event string.
     */
    @Override
    public String toString() {
        return "[E]" + super.toString()
                + " (from: " + DateTimeUtil.formatForUi(from)
                + " to: " + DateTimeUtil.formatForUi(to) + ")";
    }
}
