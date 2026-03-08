package ski.ui;

import java.util.ArrayList;

import ski.storage.Storage;
import ski.task.Task;

/**
 * Represents an object that handles showing relevant messages to user.
 * */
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
                    - 'todo [task_description]'
                    - 'deadline [task_description] /by [date/time]'
                    - 'event [task_description] /from [date/time] /to [date/time]'
            
                    To find tasks using keyword/s, enter 'find [keyword(s)]'.
                    To show the current task list, enter 'list'.
                    To mark a task as done, enter 'mark [task list number]'.
                    To unmark a task, enter 'unmark [task list number]'.
                    To delete a task, enter 'delete [task list number]'.
                    Enter 'bye' to leave.
            """;

    /**
     * Constructor that initializes Ui object.
     */
    public Ui() {

    }

    /**
     * Prints greetings messages upon starting up.
     * */
    public void showGreetingsMessage() {
        System.out.println(OPENING + "Greetings from");
        System.out.println(LOGO);
        System.out.println(GREETINGS);
    }

    /**
     * Shows user message that task failed to be added because a task with the same description
     * already exists in the tasks list.
     *
     * @param newTask Task to be added to tasks list.
     * */
    public void showAddRequestFailedMessage(Task newTask) {
        System.out.println(OPENING +
                "Failed to add '" + newTask.getDescription() + "'. It is already in the list."
                + CLOSING);
    }

    /**
     * Shows user message that task has been added to the tasks list.
     *
     * @param newTask Task to be added to tasks list.
     * */
    public void showAddRequestSuccessfulMessage(Task newTask) {
        System.out.println(OPENING + "'" + newTask.getDescription() + "' has been added." + CLOSING);
    }

    /**
     * Shows user message that task has been deleted from tasks list.
     *
     * @param listNum Task list number of task to be deleted.
     * @param description Description of task to be deleted.
     * */
    public void showDeleteRequestSuccessfulMessage(int listNum, String description) {
        System.out.println(OPENING
                + "'" + listNum + ". " + description + "'" + " has been removed from the list."
                + CLOSING);
    }

    /**
     * Shows user message that task status is already updated.
     *
     * @param listNum Task list number of task to update status of.
     * @param task Task to update status of.
     * @param status Status that task is to be updated to.
     * */
    public void showChangeTaskStatusRequestFailedMessage(int listNum, Task task, boolean status) {
        System.out.println(OPENING
                + "'" + listNum + ". " + task.getDescription() + "'" + " was previously "
                + (status ? "marked done." : "unmarked.")
                + CLOSING);
    }

    /**
     * Show user message that task status has successfully been updated.
     *
     * @param listNum Task list number of task to update status of.
     * @param task Task to update status of.
     * @param status Status that task is to be updated to.
     * */
    public void showChangeTaskStatusRequestSuccessfulMessage(int listNum, Task task, boolean status) {
        System.out.println(OPENING
                + "'" + listNum + ". " + task.getDescription() + "'" + " has been "
                + (status ? "marked done." : "unmarked.")
                + CLOSING);
    }

    /**
     * Shows user message that no task descriptions in tasks list matched keyword/s given by user.
     * */
    public void showFindRequestFailedMessage() {
        System.out.println(OPENING + "No tasks matched." + CLOSING);
    }

    /**
     * Shows user tasks from current tasks list whose descriptions matched keyword/s given by user.
     *
     * @param matchingTasks ArrayList of tasks whose descriptions matched user's keyword/s.
     * */
    public void showFindRequestSuccessfulMessage(ArrayList<Task> matchingTasks) {
        System.out.println(OPENING + "Here are the tasks that matched:");
        for (int i = 0; i < matchingTasks.size(); i++) {
            System.out.println((i + 1) + ". " + matchingTasks.get(i).toString());
        }
        System.out.println(LINE_DIVIDER + System.lineSeparator());
    }

    /**
     * Shows user message that current tasks list is empty.
     * */
    public void showListRequestEmptyMessage() {
        System.out.println(OPENING + "Your list is empty." + CLOSING);
    }

    /**
     * Shows user the current tasks list with tasks descriptions and respective deadline/event
     * time entries where applicable.
     *
     * @param tasks ArrayList of tasks that has the current tasks list.
     * */
    public void showListRequestSuccessfulMessage(ArrayList<Task> tasks) {
        System.out.println(LINE_DIVIDER);
        System.out.println("Here is the list of things:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i).toString());
        }
        System.out.println(LINE_DIVIDER + System.lineSeparator());
    }

    /**
     * Shows user message if user wrongly inputs non-integer as the task list number for 'mark', 'unmark',
     * 'delete' or 'list' requests.
     * */
    public void showInvalidTaskListNumberMessage() {
        System.out.println(OPENING
                + "Only integers are accepted as task list number."
                + CLOSING);
    }

    /**
     * Shows user message if user does specify any task list number for 'mark', 'unmark', 'delete' or
     * 'list' requests.
     * */
    public void showMissingTaskListNumberMessage() {
        System.out.println(OPENING
                + "Task list number is missing. Please indicate one."
                + CLOSING);
    }

    /**
     * Shows user message if user specifies a task list number that is greater or less than the number of tasks
     * in the current tasks list.
     * */
    public void showTaskListNumberNotExistsMessage() {
        System.out.println(OPENING
                + "Task list number does not exist."
                + CLOSING);
    }

    /**
     * Shows user message if user inputs an unknown request.
     * */
    public void showInvalidRequestMessage() {
        System.out.println(OPENING + "Invalid request." + CLOSING);
    }

    /**
     * Alerts user if task, keyword/s, deadline or event time entries are missing from user input for
     * requests that add or find tasks in tasks list.
     * */
    public void showMissingTaskOrKeywordOrDeadlineEventEntriesMessage() {
        System.out.println(OPENING + "Missing task or deadline/event time entries."
                + CLOSING);
    }

    /**
     * Alerts user that relevant parent directory/ies of file failed to be created.
     *
     * @param filePath Path of file whose parent directories failed to be created.
     * @param e Exception.
     * */
    public void showFailedToCreateDirectoriesMessage(String filePath, Exception e) {
        System.out.println(OPENING
                + "Failed to create directory/ies for " + filePath + e.getMessage()
                + System.lineSeparator() + "Please create manually."
                + CLOSING);
    }

    /**
     * Informs user that relevant file already exists in required directory/ies and program can proceed.
     *
     * @param filePath Path of file that exists.
     * */
    public void showFileAlreadyExistsMessage(String filePath) {
        System.out.println(filePath + " exists. Proceeding...");
    }

    /**
     * Alerts user that relevant file failed to be created and guides user to check if parent directory/ies
     * exists, else create manually.
     *
     * @param filePath Path of file that is unable to be created.
     * @param storage Storage object to get path of parent directory/ies of file.
     * */
    public void showFailedToCreateFileMessage(String filePath, Storage storage) {
        System.out.println("Unable to create " + filePath
                + ". Please check that " + storage.getParentPath(filePath)
                + " exists and create " + filePath + "manually.");
    }

    /**
     * Alerts user that copying of file to file failed.
     *
     * @param sourceFile Path of file to copy the contents from.
     * @param destinationFile Path of file to copy the contents to.
     * @param e Exception.
     * */
    public void showFailedToCopyFileToFileMessage(String sourceFile, String destinationFile, Exception e) {
        System.out.println(OPENING
                + "Copying " + sourceFile + " to " + destinationFile + " went wrong: " + e.getMessage()
                + System.lineSeparator() + "Check that both " + sourceFile + " and" + destinationFile
                + " exist and " + System.lineSeparator() + " manually create if needed."
                + CLOSING);
    }

    /**
     * Alerts user that file is not found.
     *
     * @param filePath Path of file that is not found.
     */
    public void showFileNotFoundMessage(String filePath) {
        System.out.println(OPENING + filePath + " not found." + System.lineSeparator()
                + "Please ensure " + filePath + " exists."
                + CLOSING);
    }

    /**
     * Alerts user that directory/ies is/are not empty when attempting to delete directory/ies.
     *
     * @param filePath Path of file.
     * @param storage Storage object to get path of parent directory/ies of file.
     * @param e Exception.
     */
    public void showDirectoryNotEmptyMessage(String filePath, Storage storage, Exception e) {
        System.out.println(OPENING + storage.getParentPath(filePath)
                + " directory not empty: " + e.getMessage() + CLOSING);
    }

    /**
     * Alerts user that file deletion failed.
     *
     * @param filePath Path of file that failed to be deleted.
     * @param e Exception.
     */
    public void showFailedToDeleteFileMessage(String filePath, Exception e) {
        System.out.println(OPENING + "Something went wrong when trying to delete "
                + filePath + ": " + e.getMessage() + CLOSING);
    }

    /**
     * Alerts user that file deletion due to insufficient permission.
     *
     * @param filePath Path of file that failed to be deleted.
     * @param e Exception.
     */
    public void showInsufficientPermissionForFileDeletionMessage(String filePath, Exception e) {
        System.out.println(OPENING + "Insufficient permission to delete " + filePath + e.getMessage()
                + CLOSING);
    }

    /**
     * Alerts user that writing to file operation went wrong.
     *
     * @param filePath Path of file that failed to be written to.
     * @param e Exception.
     */
    public void showWriteToFileErrorMessage(String filePath, Exception e) {
        System.out.println(OPENING + "Writing to " + filePath + " went wrong: "
                + e.getMessage() + CLOSING);
    }

    /**
     * Alerts user that input contains request that is not recognized.
     */
    public void showUnableToReadRequestMessage() {
        System.out.println(OPENING + "Not sure what you mean."+ CLOSING);
    }

    /**
     * Shows user goodbye message when user inputs 'bye' request before terminating the program.
     */
    public void showExitMessage() {
        System.out.println(OPENING + "Goodbye, have a nice day." + CLOSING);
    }
}
