package seedu.luke.task;

import java.time.LocalDateTime;

import seedu.luke.parser.DateTimeUtil;

public class Event extends Task {
    private final LocalDateTime from;
    private final LocalDateTime to;

    public Event(String description, LocalDateTime from, LocalDateTime to) {
        super(description);
        this.from = from;
        this.to = to;
    }

    public LocalDateTime getFrom() {
        return from;
    }

    public LocalDateTime getTo() {
        return to;
    }

    public String getFromForStorage() {
        return DateTimeUtil.formatForStorage(from);
    }

    public String getToForStorage() {
        return DateTimeUtil.formatForStorage(to);
    }


    @Override
    public String toString() {
        return "[E]" + super.toString()
                + " (from: " + DateTimeUtil.formatForUi(from)
                + " to: " + DateTimeUtil.formatForUi(to) + ")";
    }
}
