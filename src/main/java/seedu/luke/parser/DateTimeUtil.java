package seedu.luke.parser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import seedu.luke.exception.LukeException;

/**
 * Utility class for parsing and formatting date-time values used by Luke.
 * Provides consistent formats for user input, UI display, and file storage.
 */
public class DateTimeUtil {

    /**
     * Date-time format expected from user input and storage.
     */
    private static final DateTimeFormatter INPUT = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");

    /**
     * Date-time format used for displaying dates in the UI.
     */
    private static final DateTimeFormatter UI = DateTimeFormatter.ofPattern("MMM dd yyyy, HH:mm");

    /**
     * Parses a date-time string into a LocalDateTime object.
     * <p>
     * Expected format: yyyy-MM-dd HHmm
     * Example: 2026-02-25 0028
     *
     * @param s Date-time string provided by the user.
     * @return Parsed LocalDateTime.
     * @throws LukeException If the date-time format is invalid.
     */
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

    /**
     * Formats a LocalDateTime for display in the UI.
     *
     * @param dayTime Date-time to format.
     * @return Formatted UI date-time string.
     */
    public static String formatForUi(LocalDateTime dayTime) {
        return dayTime.format(UI);
    }

    /**
     * Formats a LocalDateTime for persistent storage.
     *
     * @param dayTime Date-time to format.
     * @return Storage-compatible date-time string.
     */
    public static String formatForStorage(LocalDateTime dayTime) {
        return dayTime.format(INPUT);
    }
}