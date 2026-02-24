package seedu.luke.command;

import seedu.luke.exception.LukeException;
import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

public class InvalidCommand extends Command {
    private final String message;

    public InvalidCommand(String message) {
        this.message = message;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException {
        throw new LukeException(message);
    }
}