import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Luke {
    public static final String BYE = "bye";
    public static final String LIST = "list";
    public static final String MARK = "mark";
    public static final String UNMARK = "unmark";
    public static final String TODO = "todo";
    public static final String DEADLINE = "deadline";
    public static final String EVENT = "event";
    public static final String DELETE = "delete";

    private static Storage storage;

    public static void main(String[] args) {
        Path savePath = Paths.get("data", "luke_list.txt");
        storage = new Storage(savePath);

        TaskList tasks = new TaskList(storage.load());

        Ui ui = new Ui();

        ui.showWelcome();

        while (true) {
            String input = ui.readCommand();
            String command = input.split(" ")[0];

            try {
                switch (command) {
                case BYE:
                    ui.showBye();
                    return;
                case LIST:
                    ui.showList(tasks);
                    continue;
                case MARK:
                    executeMark(input, tasks, ui);
                    continue;
                case UNMARK:
                    executeUnmark(input, tasks, ui);
                    continue;
                case TODO: {
                    Task t = parseTodo(input);
                    addAndSaveTask(tasks, t, storage, ui);
                    ui.showAdded(t, tasks.size());
                    continue;
                }
                case DEADLINE: {
                    Task t = parseDeadline(input);
                    addAndSaveTask(tasks, t, storage, ui);
                    ui.showAdded(t, tasks.size());
                    continue;
                }
                case EVENT: {
                    Task t = parseEvent(input);
                    addAndSaveTask(tasks, t, storage, ui);
                    ui.showAdded(t, tasks.size());
                    continue;
                }
                case DELETE: {
                    executeDelete(input, tasks, ui);
                    break;
                }
                default:
                    throw new LukeException(
                            "OOPS!!! I'm sorry, but I don't know what that means :-("
                    );
                }
            } catch (LukeException e) {
                ui.showError(e.getMessage());
            }
        }

    }

    /**
     * Marks the specified task as done, based on the user input.
     *
     * @param input Full user command (e.g., "mark 2").
     * @param tasks Current list of tasks.
     */
    private static void executeMark(String input, TaskList tasks, Ui ui) throws LukeException {
        int taskNumber = parseTaskIndex(input, tasks, "mark");
        Task task = tasks.get(taskNumber);
        task.markDone();
        executeStorage(tasks, storage, ui);

        ui.showMarked(task);
    }

    /**
     * Unmarks the specified task as not done, based on the user input.
     *
     * @param input Full user command (e.g., "unmark 2").
     * @param tasks Current list of tasks.
     */
    private static void executeUnmark(String input, TaskList tasks, Ui ui) throws LukeException {
        int taskNumber = parseTaskIndex(input, tasks, "unmark");
        Task task = tasks.get(taskNumber);
        task.unmarkDone();
        executeStorage(tasks, storage, ui);

        ui.showUnmarked(task);
    }

    private static void executeDelete(String input, TaskList tasks, Ui ui)
            throws LukeException {
        int index = parseTaskIndex(input, tasks, "delete");

        Task removedTask = tasks.remove(index);
        executeStorage(tasks, storage, ui);

        ui.showDeleted(removedTask, tasks.size());

    }

    private static void addAndSaveTask(TaskList tasks, Task t, Storage storage, Ui ui) {
        tasks.add(t);
        executeStorage(tasks, storage, ui);
    }

    private static void executeStorage(TaskList tasks, Storage storage, Ui ui) {
        try {
            storage.save(tasks);
        } catch (IOException e) {
            ui.showError("OOPS!!! I couldn't save your tasks to disk.");
        }
    }

    /**
     * Parses an "event" command into an {@link Event} task.
     * Expected format: event <desc> /from <start> /to <end>
     *
     * @param input Full user command.
     * @return An {@link Event} representing the parsed input.
     */
    private static Task parseEvent(String input) throws LukeException {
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

        return new Event(description, from, to);
    }

    /**
     * Parses a "todo" command into a {@link Todo} task.
     * Expected format: todo <desc>
     *
     * @param input Full user command.
     * @return A {@link Todo} representing the parsed input.
     */
    private static Task parseTodo(String input) throws LukeException {
        String description = input.substring("todo".length()).trim();
        if (description.isEmpty()) {
            throw new LukeException("OOPS!!! The description of todo cannot be empty.");
        }

        return new Todo(description);
    }

    /**
     * Parses a "deadline" command into a {@link Deadline} task.
     * Expected format: deadline <desc> /by <time>
     *
     * @param input Full user command.
     * @return A {@link Deadline} representing the parsed input.
     */
    private static Task parseDeadline(String input) throws LukeException {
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


        return new Deadline(description, by);
    }

    private static int parseTaskIndex(String input, TaskList tasks, String commandWord)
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
            throw new LukeException("OOPS!!! Task number must be between 1 and " + tasks.size() + ".");
        }

        return oneBasedIndex - 1;
    }




}
