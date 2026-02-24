package seedu.luke.command;

import java.io.IOException;

import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;
import seedu.luke.exception.LukeException;

public abstract class Command {
    public abstract void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException;

    public boolean isExit(){
        return false;
    }

    protected void save(TaskList tasks, Storage storage, Ui ui) {
        try {
            storage.save(tasks);
        } catch (IOException e) {
            ui.showError("OOPS!!! I couldn't save your tasks to disk.");
        }
    }

}
