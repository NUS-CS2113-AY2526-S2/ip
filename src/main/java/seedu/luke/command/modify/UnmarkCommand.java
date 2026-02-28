package seedu.luke.command.modify;

import seedu.luke.command.Command;
import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

public class UnmarkCommand extends Command {
    private final String input;

    public UnmarkCommand(String input) {
        this.input = input;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException {
        int index = Parser.parseTaskIndex(input, tasks, "unmark");
        Task task = tasks.get(index);
        task.unmarkDone();
        save(tasks, storage, ui);
        ui.showUnmarked(task);
    }
}