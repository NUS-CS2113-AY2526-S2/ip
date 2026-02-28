package seedu.luke.command.modify;

import seedu.luke.command.Command;
import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

public class DeleteCommand extends Command {
    private final String input;

    public DeleteCommand(String input) {
        this.input = input;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException {
        int index = Parser.parseTaskIndex(input, tasks, "delete");
        Task removedTask = tasks.remove(index);
        save(tasks, storage, ui);
        ui.showDeleted(removedTask, tasks.size());
    }
}