package seedu.luke.command;

import seedu.luke.exception.LukeException;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;
import seedu.luke.storage.Storage;

import java.util.ArrayList;

public class FindCommand extends Command {
    private final String keyword;

    public FindCommand(String input) throws LukeException {
        String rest = input.substring("find".length()).trim();
        if (rest.isEmpty()) {
            throw new LukeException("OOPS!!! Please provide a keyword. Example: find book");
        }
        this.keyword = rest;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        ArrayList<Task> matches = tasks.findByKeyword(keyword);
        ui.showFindResults(matches);
    }
}