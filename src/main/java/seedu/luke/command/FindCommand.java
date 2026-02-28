package seedu.luke.command;

import java.util.ArrayList;

import seedu.luke.exception.LukeException;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Command that searches the task list for tasks containing a given keyword.
 * Displays all matching tasks to the user.
 */
public class FindCommand extends Command {

    /**
     * Keyword used for searching task descriptions.
     */
    private final String keyword;

    /**
     * Creates a FindCommand by extracting the keyword from user input.
     *
     * @param input Full user command (e.g., "find book").
     * @throws LukeException If the keyword is missing.
     */
    public FindCommand(String input) throws LukeException {
        String rest = input.substring("find".length()).trim();
        if (rest.isEmpty()) {
            throw new LukeException("OOPS!!! Please provide a keyword. Example: find book");
        }
        this.keyword = rest;
    }

    /**
     * Finds tasks containing the keyword and shows the results to the user.
     *
     * @param tasks   Current task list.
     * @param ui      UI handler for displaying results.
     * @param storage Storage handler (unused).
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        ArrayList<Task> matches = tasks.findByKeyword(keyword);
        ui.showFindResults(matches);
    }
}