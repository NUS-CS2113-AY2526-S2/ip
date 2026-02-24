package seedu.luke.task;

import seedu.luke.parser.DateTimeUtil;
import java.time.LocalDateTime;

public class Deadline extends Task {
    private final LocalDateTime by;

    public Deadline(String description, LocalDateTime by) {
        super(description);
        this.by = by;
    }

    public LocalDateTime getBy() {
        return by;
    }

    public String getByForStorage() {
        return DateTimeUtil.formatForStorage(by);
    }

    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + DateTimeUtil.formatForUi(by) + ")";
    }
}
