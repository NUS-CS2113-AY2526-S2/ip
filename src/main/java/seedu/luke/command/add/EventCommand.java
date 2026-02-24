package seedu.luke.command.add;

import seedu.luke.command.Command;
import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

public class EventCommand extends Command {
    private final Task task;

    public EventCommand(String input) throws LukeException {
        this.task = Parser.parseEvent(input);
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        tasks.add(task);
        save(tasks, storage, ui);
        ui.showAdded(task, tasks.size());
    }
}
