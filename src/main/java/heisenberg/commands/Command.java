package heisenberg.commands;

import heisenberg.exceptions.HeisenbergException;
import heisenberg.storage.Storage;
import heisenberg.tasks.TaskList;
import heisenberg.ui.Ui;

/**
 * Represents an executable command in the Heisenberg chatbot.
 */
public abstract class Command {

    /**
     * Executes the command with the given task list, UI, and storage.
     *
     * @param tasks The current task list.
     * @param ui The UI handler for displaying output.
     * @param storage The storage handler for saving data.
     * @throws HeisenbergException If an error occurs during execution.
     */
    public abstract void execute(TaskList tasks, Ui ui, Storage storage) throws HeisenbergException;

    /**
     * Returns whether this command signals the application to exit.
     *
     * @return {@code true} if the app should exit, {@code false} otherwise.
     */
    public boolean isExit() {
        return false;
    }
}