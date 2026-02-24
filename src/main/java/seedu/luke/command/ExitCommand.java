package seedu.luke.command;

import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;
import seedu.luke.exception.LukeException;

public class ExitCommand extends Command {
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException {
        ui.showBye();
    }

    @Override
    public boolean isExit() {
        return true;
    }
}