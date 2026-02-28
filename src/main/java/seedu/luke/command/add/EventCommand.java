package seedu.luke.command.add;

import seedu.luke.command.Command;
import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Command that adds an {@link seedu.luke.task.Event} task to the task list.
 * The event details are parsed from the raw user input.
 */
public class EventCommand extends Command {

    /** Event task to be added. */
    private final Task task;

    /**
     * Creates an EventCommand by parsing the user input into an event task.
     *
     * @param input Full user command (e.g., "event meeting /from 2019-10-15 1800 /to 2019-10-15 2000").
     * @throws LukeException If the input format is invalid or required fields are missing.
     */
    public EventCommand(String input) throws LukeException {
        this.task = Parser.parseEvent(input);
    }

    /**
     * Adds the parsed event task into the list, saves the updated list, and shows confirmation.
     *
     * @param tasks Current task list.
     * @param ui UI handler for displaying messages.
     * @param storage Storage handler for saving tasks.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        tasks.add(task);
        save(tasks, storage, ui);
        ui.showAdded(task, tasks.size());
    }
}
