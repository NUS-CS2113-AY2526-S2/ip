package ski.ui;

import java.io.IOException;
import java.util.ArrayList;

import ski.task.Task;

public class Ui {
    private static final String LINE_DIVIDER = "--------------------------------------------------------------";
    private static final String OPENING = LINE_DIVIDER + System.lineSeparator();
    private static final String CLOSING = System.lineSeparator() + LINE_DIVIDER + System.lineSeparator();
    private static final String LOGO = """
                 _____   __  __    _____
                |  _ _|  | |/ /   |_   _|
                |_ _ _   |   /      | |
                 _ _  |  | |\\ \\   __| |__
                |_____|  |_| \\_\\ |_______|
            """;
    private static final String GREETINGS = """
            Welcome. What would you like to do today?
            
                    To add a new todo, deadline  or event, enter:
                    - 'todo [task name]'
                    - 'deadline [task name] /by [date/time]'
                    - 'event [task name] /from [date/time] /to [date/time]'
            
                    To show the current task list, enter 'list'.
                    To mark a task as done, enter 'mark [task list number]'.
                    To unmark a task, enter 'unmark [task list number]'.
                    To delete a task, enter 'delete [task list number]'.
                    Enter 'bye' to leave.
            """;

    public Ui() {

    }

    public void showGreetingsMessage() {
        System.out.println(OPENING + "Greetings from");
        System.out.println(LOGO);
        System.out.println(GREETINGS);
    }

    public void showAddRequestFailedMessage(Task newTask) {
        System.out.println(OPENING +
                "Failed to add '" + newTask.getDescription() + "'. It is already in the list."
                + CLOSING);
    }

    public void showAddRequestSuccessfulMessage(Task newTask) {
        System.out.println(OPENING + "'" + newTask.getDescription() + "' has been added." + CLOSING);
    }

    public void showDeleteRequestSuccessfulMessage(int listNum, String description) {
        System.out.println(OPENING
                + "'" + listNum + ". " + description + "'" + " has been removed from the list."
                + CLOSING);
    }

    public void showChangeTaskStatusRequestFailedMessage(int listNum, Task task, boolean status) {
        System.out.println(OPENING
                + "'" + listNum + ". " + task.getDescription() + "'" + " was previously "
                + (status ? "marked done." : "unmarked.")
                + CLOSING);
    }

    public void showChangeTaskStatusRequestSuccessfulMessage(int listNum, Task task, boolean status) {
        System.out.println(OPENING
                + "'" + listNum + ". " + task.getDescription() + "'" + " has been "
                + (status ? "marked done." : "unmarked.")
                + CLOSING);
    }

    public void showListRequestEmptyMessage() {
        System.out.println(OPENING + "Your list is empty." + CLOSING);
    }

    public void showListRequestSuccessfulMessage(ArrayList<Task> tasks) {
        System.out.println(LINE_DIVIDER);
        System.out.println("Here is the list of things:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i).toString());
        }
        System.out.println(LINE_DIVIDER + System.lineSeparator());
    }

    public void showInvalidTaskListNumberMessage() {
        System.out.println(OPENING
                + "Only integers are accepted as task list number."
                + CLOSING);
    }

    public void showMissingTaskListNumberMessage() {
        System.out.println(OPENING
                + "Task list number is missing. Please indicate one."
                + CLOSING);
    }

    public void showTaskListNumberNotExistsMessage() {
        System.out.println(OPENING
                + "Task list number does not exist."
                + CLOSING);
    }

    public void showFileNotFoundMessage() {
        System.out.println(OPENING + "File not found" + CLOSING);
    }

    public void showInvalidRequestMessage() {
        System.out.println(OPENING + "Invalid request." + CLOSING);
    }

    public void showMissingTaskOrDeadlineOrEventEntriesMessage() {
        System.out.println(OPENING + "Missing task entry, or missing deadline/event time entries."
                + CLOSING);
    }

    public void showWriteToFileErrorMessage(IOException e) {
        System.out.println(OPENING + "Writing to file went wrong: "
                + e.getMessage() + CLOSING);
    }

    public void showUnableToReadRequestMessage() {
        System.out.println(OPENING +"Not sure what you mean."+CLOSING);
    }

    public void showExitMessage() {
        System.out.println(OPENING + "Goodbye, have a nice day." + CLOSING);
    }
}
