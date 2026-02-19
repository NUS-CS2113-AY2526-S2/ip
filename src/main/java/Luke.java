import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Luke {
    public static final int UNMARK_INDEX = 7;
    public static final int MARK_INDEX = 5;

    private static final String LINE =
            "    ________________________________________________________";
    private static final String SPACE =
            "    ";

    private static Storage storage;

    public static void main(String[] args) {
        Path savePath = Paths.get("data", "luke_list.txt");
        storage = new Storage(savePath);

        Scanner in = new Scanner(System.in);
        ArrayList<Task> tasks = storage.load();

        executeIntro();

        while (true) {
            String input = in.nextLine().trim();
            String command = input.split(" ")[0];

            try {
                switch (command) {
                case "bye":
                    executeBye();
                    return;
                case "list":
                    executeList(tasks);
                    continue;
                case "mark":
                    executeMark(input, tasks);
                    continue;
                case "unmark":
                    executeUnmark(input, tasks);
                    continue;
                case "todo": {
                    Task t = parseTodo(input);
                    addAndSaveTask(tasks, t, storage);
                    executeAddedResponse(t, tasks.size());
                    continue;
                }
                case "deadline": {
                    Task t = parseDeadline(input);
                    addAndSaveTask(tasks, t, storage);
                    executeAddedResponse(t, tasks.size());
                    continue;
                }
                case "event": {
                    Task t = parseEvent(input);
                    addAndSaveTask(tasks, t, storage);
                    executeAddedResponse(t, tasks.size());
                    continue;
                }
                case "delete": {
                    executeDelete(input, tasks);
                    break;
                }
                default:
                    throw new LukeException(
                            "OOPS!!! I'm sorry, but I don't know what that means :-("
                    );
                }
            } catch (LukeException e) {
                receiveError(e.getMessage());
            }
        }

    }

    /**
     * Format Error Message
     */
    private static void receiveError(String e) {
        System.out.println(LINE);
        System.out.println(SPACE + "  " + e);
        System.out.println(LINE);
    }

    /**
     * Prints the confirmation message after a task is added.
     *
     * @param task The task that was added.
     * @param size The total number of tasks after adding.
     */
    private static void executeAddedResponse(Task task, int size) {
        System.out.println(LINE);
        System.out.println(SPACE + " Got it. I've added this task: ");
        System.out.println(SPACE + "   " + task);
        System.out.println(SPACE + " Now you have " + size + " tasks in the list");
        System.out.println(LINE);
    }

    /**
     * Marks the specified task as done, based on the user input.
     *
     * @param input Full user command (e.g., "mark 2").
     * @param tasks Current list of tasks.
     */
    private static void executeMark(String input, ArrayList<Task> tasks) throws LukeException {
        int taskNumber = parseTaskIndex(input, tasks, "mark");
        Task task = tasks.get(taskNumber);
        task.markDone();
        executeStorage(tasks, storage);

        System.out.println(LINE);
        System.out.println(SPACE + " Nice! I've marked this task as done:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    /**
     * Unmarks the specified task as not done, based on the user input.
     *
     * @param input Full user command (e.g., "unmark 2").
     * @param tasks Current list of tasks.
     */
    private static void executeUnmark(String input, ArrayList<Task> tasks) throws LukeException {
        int taskNumber = parseTaskIndex(input, tasks, "unmark");
        Task task = tasks.get(taskNumber);
        task.unmarkDone();
        executeStorage(tasks, storage);


        System.out.println(LINE);
        System.out.println(SPACE + " OK! I've marked this task as not done yet:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    /**
     * Prints the greeting shown at the start of the program.
     */
    private static void executeIntro() {
        AsciiName.printBigName("Luke");
        System.out.println(LINE);
        System.out.println(SPACE + "Hello! I'm Luke");
        System.out.println(SPACE + "What can I do for you?");
        System.out.println(LINE);
    }

    /**
     * Prints all tasks currently stored in the list.
     *
     * @param tasks Current list of tasks.
     */
    private static void executeList(ArrayList<Task> tasks) {
        System.out.println(LINE);
        if (tasks.isEmpty()) {
            System.out.println(SPACE + "Your list is empty");
        } else {
            System.out.println(SPACE + " Here are the tasks in your list:");
            int index = 1;
            for (Task task : tasks) {
                System.out.println(SPACE + " " + index + ". " + task);
                index++;
            }
        }
        System.out.println(LINE);
    }

    /**
     * Prints the goodbye message and divider lines.
     */
    private static void executeBye() {
        System.out.println(LINE);
        System.out.println(SPACE + " Bye. Hope to see you again soon!");
        System.out.println(LINE);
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

    private static int parseTaskIndex(String input, ArrayList<Task> tasks, String commandWord)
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

    private static void executeDelete(String input, ArrayList<Task> tasks)
            throws LukeException {
        int index = parseTaskIndex(input, tasks, "delete");

        Task removedTask = tasks.remove(index);
        executeStorage(tasks, storage);

        System.out.println(LINE);
        System.out.println(SPACE + " Noted. I've removed this task:");
        System.out.println(SPACE + "   " + removedTask);
        System.out.println(SPACE + " Now you have " + tasks.size() + " tasks in the list.");
        System.out.println(LINE);

    }

    private static void addAndSaveTask(ArrayList<Task> tasks, Task t, Storage storage) {
        tasks.add(t);
        executeStorage(tasks, storage);
    }

    private static void executeStorage(ArrayList<Task> tasks, Storage storage) {
        try {
            storage.save(tasks);
        } catch (IOException e) {
            receiveError("OOPS!!! I couldn't save your tasks to disk.");
        }
    }


}
