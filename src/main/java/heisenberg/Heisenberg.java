package heisenberg;

import heisenberg.commands.Command;
import heisenberg.exceptions.HeisenbergException;
import heisenberg.parser.Parser;
import heisenberg.storage.Storage;
import heisenberg.tasks.TaskList;
import heisenberg.ui.HeisenbergMessages;
import heisenberg.ui.Ui;

/**
 * Represents the Heisenberg chatbot application.
 * Manages initialisation, the main run loop, and coordinates between
 * the UI, storage, and task list.
 */
public class Heisenberg {

    private final Ui ui;
    private final Storage storage;
    private TaskList tasks;

    /**
     * Creates a Heisenberg instance and loads tasks from the specified file path.
     *
     * @param filePath The path to the file used for saving and loading tasks.
     */
    public Heisenberg(String filePath) {
        ui = new Ui();
        storage = new Storage(filePath);
        tasks = new TaskList();
        try {
            storage.load(tasks);
        } catch (HeisenbergException e) {
            ui.showError("Could not load save file.");
        }
    }

    /**
     * Entry point of the application.
     * Enables test mode if "test" is passed as a command-line argument.
     *
     * @param args Command-line arguments.
     */
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("test")) {
            HeisenbergMessages.setTestMode(true);
        }
        new Heisenberg("data/heisenberg.txt").run();
    }

    /**
     * Starts the main loop of the chatbot, reading and executing commands
     * until the user exits.
     */
    public void run() {
        ui.showWelcome();
        boolean isExit = false;

        while (!isExit) {
            try {
                String fullCommand = ui.readCommand();
                Command c = Parser.parse(fullCommand);
                c.execute(tasks, ui, storage);
                isExit = c.isExit();
            } catch (HeisenbergException e) {
                ui.showError(e.getMessage());
            }
        }
    }
}