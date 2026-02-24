package seedu.luke.command;

import seedu.luke.exception.LukeException;
import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Command that displays all tasks currently stored in the task list.
 */
public class ListCommand extends Command {

    /**
     * Executes the list command by showing all tasks to the user.
     *
     * @param tasks   Current task list.
     * @param ui      UI handler for displaying tasks.
     * @param storage Storage handler (unused).
     * @throws LukeException Not thrown in this implementation.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException {
        ui.showList(tasks);
    }
}