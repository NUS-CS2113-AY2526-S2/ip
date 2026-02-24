package seedu.luke;

import java.nio.file.Path;
import java.nio.file.Paths;

import seedu.luke.command.Command;
import seedu.luke.exception.LukeException;
import seedu.luke.parser.Parser;
import seedu.luke.storage.Storage;
import seedu.luke.task.TaskList;
import seedu.luke.ui.Ui;


public class Luke {
    private static Storage storage;

    public static void main(String[] args) {
        Path savePath = Paths.get("data", "luke_list.txt");
        storage = new Storage(savePath);

        TaskList tasks = new TaskList(storage.load());

        Ui ui = new Ui();
        ui.showWelcome();
        
        boolean isExit = false;

        while (!isExit) {
            String input = ui.readCommand();

            try {
                Command command = Parser.parse(input);
                command.execute(tasks, ui, storage);
                isExit = command.isExit();
            } catch (LukeException e) {
                ui.showError(e.getMessage());
            }
        }
    }

}
