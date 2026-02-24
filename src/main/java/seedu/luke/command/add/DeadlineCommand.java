package seedu.luke.command.add;

import seedu.luke.command.Command;
import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Command that adds a {@link seedu.luke.task.Deadline} task to the task list.
 * The task details are parsed from the raw user input.
 */
public class DeadlineCommand extends Command {

    /**
     * Deadline task to be added.
     */
    private final Task task;

    /**
     * Creates a DeadlineCommand by parsing the user input into a deadline task.
     *
     * @param input Full user command (e.g., "deadline borrow book /by 2019-10-15 1800").
     * @throws LukeException If the input format is invalid or required fields are missing.
     */
    public DeadlineCommand(String input) throws LukeException {
        this.task = Parser.parseDeadline(input);
    }

    /**
     * Adds the parsed deadline task into the list, saves the updated list, and shows confirmation.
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