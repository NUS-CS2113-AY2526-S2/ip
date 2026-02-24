package seedu.luke;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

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
            String command = Parser.getCommandWord(input);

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
                    Task t = Parser.parseTodo(input);
                    addAndSaveTask(tasks, t, storage, ui);
                    ui.showAdded(t, tasks.size());
                    continue;
                }
                case DEADLINE: {
                    Task t = Parser.parseDeadline(input);
                    addAndSaveTask(tasks, t, storage, ui);
                    ui.showAdded(t, tasks.size());
                    continue;
                }
                case EVENT: {
                    Task t = Parser.parseEvent(input);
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
        int taskNumber = Parser.parseTaskIndex(input, tasks, "mark");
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
        int taskNumber = Parser.parseTaskIndex(input, tasks, "unmark");
        Task task = tasks.get(taskNumber);
        task.unmarkDone();
        executeStorage(tasks, storage, ui);

        ui.showUnmarked(task);
    }

    private static void executeDelete(String input, TaskList tasks, Ui ui) throws LukeException {
        int index = Parser.parseTaskIndex(input, tasks, "delete");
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
}
