package seedu.luke.parser;

import java.time.LocalDateTime;

import seedu.luke.command.Command;
import seedu.luke.command.ExitCommand;
import seedu.luke.command.FindCommand;
import seedu.luke.command.InvalidCommand;
import seedu.luke.command.ListCommand;
import seedu.luke.command.add.DeadlineCommand;
import seedu.luke.command.add.EventCommand;
import seedu.luke.command.add.TodoCommand;
import seedu.luke.command.modify.DeleteCommand;
import seedu.luke.command.modify.MarkCommand;
import seedu.luke.command.modify.UnmarkCommand;
import seedu.luke.exception.LukeException;
import seedu.luke.task.Deadline;
import seedu.luke.task.Event;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.task.Todo;

/**
 * Parses user input into executable {@link Command} objects.
 * Also provides helper methods for parsing task creation commands and task indices.
 */
public class Parser {

    /**
     * List of command words
     */
    public static final String BYE = "bye";
    public static final String LIST = "list";
    public static final String MARK = "mark";
    public static final String UNMARK = "unmark";
    public static final String DELETE = "delete";
    public static final String TODO = "todo";
    public static final String DEADLINE = "deadline";
    public static final String EVENT = "event";
    public static final String FIND = "find";

    /**
     * Extracts the command word (first token) from the user input.
     *
     * @param input Full user command.
     * @return Command word.
     */
    public static String getCommandWord(String input) {
        return input.trim().split("\\s+")[0];
    }

    /**
     * Parses raw user input into a corresponding {@link Command} object.
     *
     * @param input Raw user input.
     * @return Command object representing the requested action.
     * @throws LukeException If input is empty or invalid.
     */
    public static Command parse(String input) throws LukeException {
        if (input == null || input.trim().isEmpty()) {
            throw new LukeException("OOPS!!! Please enter a command.");
        }

        String commandWord = getCommandWord(input);

        switch (commandWord) {
        case BYE:
            return new ExitCommand();
        case LIST:
            return new ListCommand();
        case MARK:
            return new MarkCommand(input);
        case UNMARK:
            return new UnmarkCommand(input);
        case DELETE:
            return new DeleteCommand(input);
        case TODO:
            return new TodoCommand(input);
        case DEADLINE:
            return new DeadlineCommand(input);
        case EVENT:
            return new EventCommand(input);
        case FIND:
            return new FindCommand(input);
        default:
            return new InvalidCommand("OOPS!!! I'm sorry, but I don't know what that means :-(");
        }
    }

    /**
     * Parses a todo command input into a {@link Todo} task.
     *
     * @param input Full user command (e.g., "todo borrow book").
     * @return Created todo task.
     * @throws LukeException If the description is missing.
     */
    public static Task parseTodo(String input) throws LukeException {
        String description = input.substring("todo".length()).trim();
        if (description.isEmpty()) {
            throw new LukeException("OOPS!!! The description of todo cannot be empty.");
        }

        return new Todo(description);
    }


    /**
     * Parses a deadline command input into a {@link Deadline} task.
     * Expected format: deadline &lt;description&gt; /by &lt;time&gt;
     *
     * @param input Full user command.
     * @return Created deadline task.
     * @throws LukeException If the description/time is missing or the date-time format is invalid.
     */
    public static Task parseDeadline(String input) throws LukeException {
        String rest = input.substring("deadline".length()).trim();
        if (rest.isEmpty()) {
            throw new LukeException("OOPS!!! The description of a deadline cannot be empty.");
        }

        String[] parts = rest.split(" /by ", 2);
        if (parts.length < 2) {
            throw new LukeException("OOPS!!! Please use the format: deadline <description> /by <time>.");
        }

        String description = parts[0].trim();
        String by = parts[1].trim();
        if (description.isEmpty() || by.isEmpty()) {
            throw new LukeException("OOPS!!! Deadline description and time cannot be empty.");
        }

        LocalDateTime byLocalDateTime = DateTimeUtil.parseDeadlineDateTime(by);

        return new Deadline(description, byLocalDateTime);
    }

    /**
     * Parses an event command input into an {@link Event} task.
     * Expected format: event &lt;description&gt; /from &lt;time&gt; /to &lt;time&gt;
     *
     * @param input Full user command.
     * @return Created event task.
     * @throws LukeException If required fields are missing or the date-time format is invalid.
     */
    public static Task parseEvent(String input) throws LukeException {
        String rest = input.substring("event".length()).trim();
        if (rest.isEmpty()) {
            throw new LukeException("OOPS!!! The description of an event cannot be empty.");
        }

        String[] parts = rest.split(" /from | /to ");
        if (parts.length < 3) {
            throw new LukeException("OOPS!!! Please use format: event <desc> /from <time> /to <time>.");
        }

        String description = parts[0].trim();
        String from = parts[1].trim();
        String to = parts[2].trim();
        if (description.isEmpty() || from.isEmpty() || to.isEmpty()) {
            throw new LukeException("OOPS!!! Event description and time cannot be empty.");
        }

        LocalDateTime fromLocalDateTime = DateTimeUtil.parseDeadlineDateTime(from);
        LocalDateTime toLocalDateTime = DateTimeUtil.parseDeadlineDateTime(to);

        return new Event(description, fromLocalDateTime, toLocalDateTime);
    }

    /**
     * Extracts a task index from commands such as "mark 2" or "delete 3".
     * Returns a zero-based index suitable for use with {@link TaskList}.
     *
     * @param input       Full user command.
     * @param tasks       Current task list.
     * @param commandWord Command keyword used for error messages.
     * @return Zero-based task index.
     * @throws LukeException If the list is empty, the index is missing, non-numeric, or out of range.
     */
    public static int parseTaskIndex(String input, TaskList tasks, String commandWord)
            throws LukeException {

        if (tasks.isEmpty()) {
            throw new LukeException("OOPS!!! Your task list is empty");
        }

        String[] tokens = input.trim().split("\\s+", 2);

        if (tokens.length < 2 || tokens[1].trim().isEmpty()) {
            throw new LukeException("OOPS!!! Please provide a task number. Example: " + commandWord + " 1");
        }

        int oneBasedIndex;
        try {
            oneBasedIndex = Integer.parseInt(tokens[1].trim());
        } catch (NumberFormatException e) {
            throw new LukeException("OOPS!!! Task number must be an integer. Example: " + commandWord + " 1");
        }

        if (oneBasedIndex < 1 || oneBasedIndex > tasks.size()) {
            throw new LukeException("OOPS!!! Task number is invalid here. Please check again");
        }

        return oneBasedIndex - 1;
    }
}
