package ski.ui;

import java.util.ArrayList;

import ski.storage.Storage;
import ski.task.Task;

public class Ui {
    private static final String LINE_DIVIDER = "-----------------------------------------------------------------------";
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

    public void showFindRequestFailedMessage() {
        System.out.println(OPENING + "No tasks matched." + CLOSING);
    }

    public void showFindRequestSuccessfulMessage(ArrayList<Task> matchingTasks) {
        System.out.println(OPENING + "Here are the tasks that matched:");
        for (int i = 0; i < matchingTasks.size(); i++) {
            System.out.println((i + 1) + ". " + matchingTasks.get(i).toString());
        }
        System.out.println(LINE_DIVIDER + System.lineSeparator());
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

    public void showInvalidRequestMessage() {
        System.out.println(OPENING + "Invalid request." + CLOSING);
    }

    public void showMissingTaskOrDeadlineEventEntriesMessage() {
        System.out.println(OPENING + "Missing task or deadline/event time entries."
                + CLOSING);
    }

    public void showFailedToCreateDirectoriesMessage(String filePath, Exception e) {
        System.out.println(OPENING
                + "Failed to create directory/ies for " + filePath + e.getMessage()
                + System.lineSeparator() + "Please create manually."
                + CLOSING);
    }

    public void showFileAlreadyExistsMessage(String filePath) {
        System.out.println(filePath + " exists. Proceeding...");
    }

    public void showFailedToCreateFileMessage(String filePath, Storage storage) {
        System.out.println("Unable to create " + filePath
                + ". Please check that " + storage.getParentPath(filePath)
                + " exists and create " + filePath + "manually.");
    }

    public void showFailedToCopyFileToFileMessage(String sourceFile, String destinationFile, Exception e) {
        System.out.println(OPENING
                + "Copying " + sourceFile + " to " + destinationFile + " went wrong: " + e.getMessage()
                + System.lineSeparator() + "Check that both " + sourceFile + " and" + destinationFile
                + " exist and " + System.lineSeparator() + " manually create if needed."
                + CLOSING);
    }

    public void showFileNotFoundMessage(String filePath) {
        System.out.println(OPENING + filePath + " not found." + System.lineSeparator()
                + "Please ensure " + filePath + " exists."
                + CLOSING);
    }

    public void showDirectoryNotEmptyMessage(String filePath, Storage storage, Exception e) {
        System.out.println(OPENING + storage.getParentPath(filePath)
                + " directory not empty: " + e.getMessage() + CLOSING);
    }

    public void showFailedToDeleteFileMessage(String filePath, Exception e) {
        System.out.println(OPENING + "Something went wrong when trying to delete "
                + filePath + ": " + e.getMessage() + CLOSING);
    }

    public void showInsufficientPermissionForFileDeletionMessage(String filePath, Exception e) {
        System.out.println(OPENING + "Insufficient permission to delete " + filePath + e.getMessage()
                + CLOSING);
    }

    public void showWriteToFileErrorMessage(String filePath, Exception e) {
        System.out.println(OPENING + "Writing to " + filePath + " went wrong: "
                + e.getMessage() + CLOSING);
    }

    public void showUnableToReadRequestMessage() {
        System.out.println(OPENING + "Not sure what you mean."+ CLOSING);
    }

    public void showExitMessage() {
        System.out.println(OPENING + "Goodbye, have a nice day." + CLOSING);
    }
}
