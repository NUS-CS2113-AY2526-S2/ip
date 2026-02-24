package seedu.luke.command.add;

import seedu.luke.command.Command;
import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Command that adds a {@link seedu.luke.task.Todo} task to the task list.
 * The task details are parsed from the raw user input.
 */
public class TodoCommand extends Command {

    /**
     * Todo task to be added.
     */
    private final Task task;

    /**
     * Creates a TodoCommand by parsing the user input into a todo task.
     *
     * @param input Full user command (e.g., "todo borrow book").
     * @throws LukeException If the description is missing.
     */
    public TodoCommand(String input) throws LukeException {
        this.task = Parser.parseTodo(input);
    }

    /**
     * Adds the parsed todo task into the list, saves the updated list, and shows confirmation.
     *
     * @param tasks   Current task list.
     * @param ui      UI handler for displaying messages.
     * @param storage Storage handler for saving tasks.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        tasks.add(task);
        save(tasks, storage, ui);
        ui.showAdded(task, tasks.size());
    }
}
