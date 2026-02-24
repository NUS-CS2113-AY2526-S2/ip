package seedu.luke.parser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import seedu.luke.exception.LukeException;

public class DateTimeUtil {
    private static final DateTimeFormatter INPUT = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
    private static final DateTimeFormatter UI = DateTimeFormatter.ofPattern("MMM dd yyyy, HH:mm");

    public static LocalDateTime parseDeadlineDateTime(String s) throws LukeException {
        try {
            return LocalDateTime.parse(s.trim(), INPUT);
        } catch (DateTimeParseException e) {
            throw new LukeException(
                    "OOPS!!! Invalid date/time.\n"
                            + "       Use: yyyy-MM-dd HHmm (e.g., 2019-10-15 1800)"
            );
        }
    }

    public static String formatForUi(LocalDateTime dt) {
        return dt.format(UI);
    }

    public static String formatForStorage(LocalDateTime dt) {
        return dt.format(INPUT);
    }
}