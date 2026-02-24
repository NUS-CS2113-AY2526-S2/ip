package seedu.luke.command;

import seedu.luke.exception.LukeException;
import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Command that terminates the Luke application.
 * Displays a farewell message and signals the program to exit.
 */
public class ExitCommand extends Command {

    /**
     * Executes the exit command by showing the goodbye message.
     *
     * @param tasks   Current task list (unused).
     * @param ui      UI handler for displaying messages.
     * @param storage Storage handler (unused).
     * @throws LukeException Not thrown in this implementation.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException {
        ui.showBye();
    }

    /**
     * Indicates that the application should terminate after this command.
     *
     * @return true to signal application exit.
     */
    @Override
    public boolean isExit() {
        return true;
    }
}