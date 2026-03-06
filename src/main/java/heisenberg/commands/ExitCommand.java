package heisenberg.commands;

import heisenberg.storage.Storage;
import heisenberg.tasks.TaskList;
import heisenberg.ui.Ui;

/**
 * Represents a command to exit the Heisenberg chatbot.
 */
public class ExitCommand extends Command {

    /**
     * Executes the exit command by displaying the goodbye message.
     * {@inheritDoc}
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        ui.showGoodbye();
    }

    /**
     * Returns {@code true} to signal the application to exit.
     *
     * @return {@code true}.
     */
    @Override
    public boolean isExit() {
        return true;
    }
}