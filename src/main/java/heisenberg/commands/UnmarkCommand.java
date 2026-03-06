package heisenberg.commands;

import heisenberg.exceptions.HeisenbergException;
import heisenberg.storage.Storage;
import heisenberg.tasks.TaskList;
import heisenberg.ui.Ui;

/**
 * Represents a command to mark a task as not done.
 */
public class UnmarkCommand extends Command {
    private final int index;

    /**
     * Creates an UnmarkCommand for the task at the specified index.
     *
     * @param index The zero-based index of the task to unmark.
     */
    public UnmarkCommand(int index) {
        this.index = index;
    }

    /**
     * Executes the unmark command by marking the task at the stored index as not done,
     * displaying a confirmation, and saving to storage.
     * {@inheritDoc}
     * @throws HeisenbergException If the index is out of bounds or saving fails.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws HeisenbergException {
        if (index < 0 || index >= tasks.getSize()) {
            throw new HeisenbergException("That task doesn't exist. Apply yourself!");
        }
        tasks.unmarkTask(index);
        ui.showUnmarked(tasks.getTask(index));
        storage.save(tasks);
    }
}