package seedu.luke.command;

import seedu.luke.exception.LukeException;
import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;

/**
 * Represents an invalid or unrecognized user command.
 * Executing this command will throw a {@link LukeException} with an error message.
 */
public class InvalidCommand extends Command {

    /**
     * Error message to be shown to the user.
     */
    private final String message;

    /**
     * Creates an InvalidCommand with the specified error message.
     *
     * @param message Error message describing why the command is invalid.
     */
    public InvalidCommand(String message) {
        this.message = message;
    }

    /**
     * Executes the invalid command by throwing an exception containing the error message.
     *
     * @param tasks   Current task list (unused).
     * @param ui      UI handler (unused).
     * @param storage Storage handler (unused).
     * @throws LukeException Always thrown to signal an invalid command.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws LukeException {
        throw new LukeException(message);
    }
}