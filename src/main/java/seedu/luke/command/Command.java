package seedu.luke.command;

import java.io.IOException;

import seedu.luke.exception.LukeException;
import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Represents an executable user command.
 * Each command subclass implements {@link #execute(TaskList, Ui, Storage)} to perform a specific action.
 */
public abstract class Command {

    /**
     * Executes this command using the given task list, UI, and storage.
     *
     * @param tasks   Current task list.
     * @param ui      UI handler for user interaction.
     * @param storage Storage handler for persistence.
     * @throws LukeException If command execution fails due to invalid input or constraints.
     */
    public abstract void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException;

    /**
     * Indicates whether this command should cause the application to exit.
     *
     * @return True if the application should exit after this command, false otherwise.
     */
    public boolean isExit() {
        return false;
    }

    /**
     * Saves the current task list using the provided storage handler.
     * If saving fails, an error message is shown to the user.
     *
     * @param tasks   Task list to save.
     * @param storage Storage handler used to save tasks.
     * @param ui      UI handler used to show errors.
     */
    protected void save(TaskList tasks, Storage storage, Ui ui) {
        try {
            storage.save(tasks);
        } catch (IOException e) {
            ui.showError("OOPS!!! I couldn't save your tasks to disk.");
        }
    }

}
