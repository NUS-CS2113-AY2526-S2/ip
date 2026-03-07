package ski.parser;

import static ski.ui.Ski.BYE;
import static ski.ui.Ski.DEADLINE;
import static ski.ui.Ski.DELETE;
import static ski.ui.Ski.EVENT;
import static ski.ui.Ski.FIND;
import static ski.ui.Ski.LIST;
import static ski.ui.Ski.MARK;
import static ski.ui.Ski.TODO;
import static ski.ui.Ski.UNMARK;

import ski.task.Deadline;
import ski.task.Event;
import ski.task.Task;
import ski.task.TaskList;
import ski.task.ToDo;
import ski.ui.Ui;

public class Parser {

    public Parser() {

    }

    /** Returns request word from user input */
    public String parseRequest(String[] words) {
        boolean notKnownRequest = !words[0].equals(TODO) && !words[0].equals(DEADLINE)
                && !words[0].equals(EVENT) && !words[0].equals(DELETE) && !words[0].equals(MARK)
                && !words[0].equals(UNMARK) && !words[0].equals(FIND) && !words[0].equals(LIST)
                && !words[0].equals(BYE);
        if (notKnownRequest) {
            throw new IllegalArgumentException();
        }
        return words[0];
    }

    /** Checks if request requires user-provided task details, task list number, or none,
     * and extracts and returns accordingly from user input */
    public Task parseTask(String request, String[] words, TaskList taskList, Ui ui) {
        boolean noTaskDescrRequiredRequest = request.equals(LIST) || request.equals(BYE);
        if (noTaskDescrRequiredRequest) {
            return null;
        }

        boolean taskNumRequiredRequest = request.equals(DELETE) || request.equals(MARK)
                || request.equals(UNMARK);
        if (taskNumRequiredRequest) {
            try {
                int index = Integer.parseInt(words[1]) - 1;
                return taskList.getTasks().get(index);
            } catch (NumberFormatException e) {
                ui.showInvalidTaskListNumberMessage();
            } catch (ArrayIndexOutOfBoundsException e) {
                ui.showMissingTaskListNumberMessage();
            } catch (IndexOutOfBoundsException e) {
                ui.showTaskListNumberNotExistsMessage();
            }
            return null;
        }

        // Throw exception if user input is missing a required task entry.
        if (words.length < 2) {
            throw new ArrayIndexOutOfBoundsException();
        }

        if (request.equals(FIND)) {
            return new Task(words[1]);
        }


        return getTaskDetails(request, words[1]);
    }

    /** Returns details of task depending on task type */
    private Task getTaskDetails(String request, String words) {
        String[] details = words.trim().split("/");
        String description = details[0].trim();
        switch (request) {
        case "todo":
            return new ToDo(description);
        case "deadline":
            // Throw exception if user input for 'deadline' is missing a due time.
            if (details.length < 2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            String by = details[1].substring(("by".length())).trim();
            return new Deadline(description, by);
        case "event":
            // Throw exception if user input for 'event' is missing a due time frame.
            if (details.length < 3) {
                throw new ArrayIndexOutOfBoundsException();
            }
            String from = details[1].substring(("from".length())).trim();
            String to = details[2].substring(("to".length())).trim();
            return new Event(description, from, to);
        default:
            return new Task(description);
        }
    }
}
