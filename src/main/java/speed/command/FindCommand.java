package speed.command;

import speed.exception.SpeedException;
import speed.storage.Storage;
import speed.task.Task;
import speed.task.TaskList;
import speed.ui.Ui;

import java.util.ArrayList;

/**
 * Represents a command to find tasks that contain a matching keyword.
 */
public class FindCommand extends Command {
    private final String keyword;

    /**
     * Creates a FindCommand with the specified keyword.
     *
     * @param keyword The keyword to search for in task descriptions.
     */
    public FindCommand(String keyword) {
        this.keyword = keyword;
    }

    /**
     * Executes the find command by searching for tasks containing the keyword and displaying matches.
     *
     * @param tasks The task list to search through.
     * @param ui The UI for displaying the matching tasks.
     * @param storage The storage (not used).
     * @throws SpeedException If an error occurs during execution.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws SpeedException {
        ArrayList<Task> matchedTasks = tasks.find(keyword);
        ui.showFindList(matchedTasks);
    }
}
