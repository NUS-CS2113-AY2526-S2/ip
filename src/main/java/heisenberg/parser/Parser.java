package heisenberg.parser;

import heisenberg.commands.AddCommand;
import heisenberg.commands.Command;
import heisenberg.commands.DeleteCommand;
import heisenberg.commands.ExitCommand;
import heisenberg.commands.FindCommand;
import heisenberg.commands.ListCommand;
import heisenberg.commands.MarkCommand;
import heisenberg.commands.UnmarkCommand;
import heisenberg.exceptions.HeisenbergException;
import heisenberg.tasks.Deadline;
import heisenberg.tasks.Event;
import heisenberg.tasks.ToDo;

/**
 * Parses user input and validates command formats.
 */
public class Parser {
    public static final String COMMAND_TODO = "todo";
    public static final String COMMAND_DEADLINE = "deadline";
    public static final String COMMAND_EVENT = "event";
    public static final String COMMAND_MARK = "mark";
    public static final String COMMAND_UNMARK = "unmark";
    public static final String COMMAND_DELETE = "delete";
    public static final String COMMAND_BYE = "bye";
    public static final String COMMAND_LIST = "list";
    public static final String COMMAND_FIND = "find";

    private static final String DEADLINE_PREFIX = "/by";
    private static final String EVENT_FROM_PREFIX = "/from";
    private static final String EVENT_TO_PREFIX = "/to";

    /**
     * Parses the given input string and returns the corresponding Command.
     *
     * @param input The full user input string.
     * @return The Command corresponding to the user input.
     * @throws HeisenbergException If the input is unrecognised or malformed.
     */
    public static Command parse(String input) throws HeisenbergException {
        String commandWord = input.split(" ", 2)[0].toLowerCase();

        return switch (commandWord) {
            case COMMAND_LIST -> new ListCommand();
            case COMMAND_MARK -> new MarkCommand(parseIndex(input, COMMAND_MARK));
            case COMMAND_UNMARK -> new UnmarkCommand(parseIndex(input, COMMAND_UNMARK));
            case COMMAND_DELETE -> new DeleteCommand(parseIndex(input, COMMAND_DELETE));
            case COMMAND_TODO -> new AddCommand(new ToDo(parseTodo(input)));
            case COMMAND_DEADLINE -> {
                String[] dParts = parseDeadline(input);
                yield new AddCommand(new Deadline(dParts[0], dParts[1]));
            }
            case COMMAND_EVENT -> {
                String[] eParts = parseEvent(input);
                yield new AddCommand(new Event(eParts[0], eParts[1], eParts[2]));
            }
            case COMMAND_FIND -> new FindCommand(parseKeyword(input));
            case COMMAND_BYE -> new ExitCommand();
            default -> throw new HeisenbergException("I don't know what that means. Speak up!");
        };
    }

    /**
     * Parses the description from a todo command input.
     *
     * @param input The full user input string.
     * @return The todo description.
     * @throws HeisenbergException If the description is empty.
     */
    private static String parseTodo(String input) throws HeisenbergException {
        String description = input.replaceFirst(COMMAND_TODO, "").trim();
        if (description.isEmpty()) {
            throw new HeisenbergException("The description of a todo cannot be empty, Jesse!");
        }
        return description;
    }

    /**
     * Parses the description and due date from a deadline command input.
     *
     * @param input The full user input string.
     * @return A string array where index 0 is the description and index 1 is the due date.
     * @throws HeisenbergException If the format is invalid or fields are missing.
     */
    private static String[] parseDeadline(String input) throws HeisenbergException {
        if (!input.contains(DEADLINE_PREFIX)) {
            throw new HeisenbergException("Missing '" + DEADLINE_PREFIX + "' for the deadline. Stay focused!");
        }
        String cleanInput = input.replaceFirst(COMMAND_DEADLINE, "");
        String[] parts = cleanInput.split(DEADLINE_PREFIX, 2);
        String description = parts[0].trim();
        String by = parts[1].trim();

        if (description.isEmpty() || by.isEmpty()) {
            throw new HeisenbergException("Deadlines need a description and a time. Apply yourself!");
        }
        return new String[]{description, by};
    }

    /**
     * Parses the description, start time, and end time from an event command input.
     *
     * @param input The full user input string.
     * @return A string array where index 0 is the description, index 1 is from, index 2 is to.
     * @throws HeisenbergException If the format is invalid or fields are missing.
     */
    private static String[] parseEvent(String input) throws HeisenbergException {
        if (!input.contains(EVENT_FROM_PREFIX) || !input.contains(EVENT_TO_PREFIX)) {
            throw new HeisenbergException("Events need a '" + EVENT_FROM_PREFIX + "' and '" + EVENT_TO_PREFIX + "'. Apply yourself!");
        }
        String cleanInput = input.replaceFirst(COMMAND_EVENT, "");
        String[] parts = cleanInput.split(EVENT_FROM_PREFIX, 2);
        String description = parts[0].trim();

        String[] timeParts = parts[1].split(EVENT_TO_PREFIX, 2);
        if (timeParts.length < 2) {
            throw new HeisenbergException("Events need a start and end time. Don't be sloppy.");
        }
        String from = timeParts[0].trim();
        String to = timeParts[1].trim();

        if (description.isEmpty() || from.isEmpty() || to.isEmpty()) {
            throw new HeisenbergException("Events need a description, from, and to. Don't be sloppy.");
        }
        return new String[]{description, from, to};
    }

    /**
     * Parses the search keyword from a find command input.
     *
     * @param input The full user input string.
     * @return The search keyword.
     * @throws HeisenbergException If the keyword is empty.
     */
    private static String parseKeyword(String input) throws HeisenbergException {
        String keyword = input.replaceFirst(COMMAND_FIND, "").trim();
        if (keyword.isEmpty()) {
            throw new HeisenbergException("You need to give me a keyword to search for, Jesse!");
        }
        return keyword;
    }

    /**
     * Parses the task index from a mark, unmark, or delete command input.
     *
     * @param input The full user input string.
     * @param command The command word, used in error messages.
     * @return The index of the task.
     * @throws HeisenbergException If the index is missing or not a valid number.
     */
    private static int parseIndex(String input, String command) throws HeisenbergException {
        String[] parts = input.split(" ");
        if (parts.length < 2) {
            throw new HeisenbergException("You need to tell me which task to " + command + ".");
        }
        try {
            return Integer.parseInt(parts[1]) - 1;
        } catch (NumberFormatException e) {
            throw new HeisenbergException("Speak English! Give me a valid number.");
        }
    }
}