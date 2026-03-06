package heisenberg.ui;

import heisenberg.tasks.Task;
import heisenberg.tasks.TaskList;

import java.util.Scanner;

/**
 * Handles user interaction (input and output) for the Heisenberg chatbot.
 */
public class Ui {
    private static final String HORIZONTAL_LINE = "____________________________________________________________";
    private static final String INDENT = "    ";
    private static final String LOGO = " _   _       _                  _\n"
            + "| | | | ___ (_) ___  ___ _ __  | |__   ___ _ __ __ _\n"
            + "| |_| |/ _ \\| |/ __|/ _ \\ '_ \\ | '_ \\ / _ \\ '__/ _` |\n"
            + "|  _  |  __/| |\\__ \\  __/ | | || |_) |  __/ | | (_| |\n"
            + "|_| |_|\\___||_| ___/\\___|_| |_||_.__/ \\___|_|  \\__, |\n"
            + "                                               |___/\n";

    private final Scanner in;

    /**
     * Creates a Ui instance with a new Scanner reading from standard input.
     */
    public Ui() {
        this.in = new Scanner(System.in);
    }

    /**
     * Reads and returns the next line of user input.
     *
     * @return The user's input string.
     */
    public String readCommand() {
        return in.nextLine();
    }

    /**
     * Displays the welcome message and logo.
     */
    public void showWelcome() {
        System.out.println(HORIZONTAL_LINE);
        System.out.println("Say My Name\n" + LOGO);
        System.out.println("You're god dam right");
        System.out.println("So... What are you up to?");
        System.out.println(HORIZONTAL_LINE);
    }

    /**
     * Displays the goodbye message.
     */
    public void showGoodbye() {
        printLine();
        System.out.println(INDENT + "You don't need a regular chatbot. You need a *criminal* chatbot.");
        System.out.println(INDENT + "S'all good, man! See you in court.");
        printLine();
    }

    /**
     * Prints a horizontal divider line.
     */
    public void printLine() {
        System.out.println(INDENT + HORIZONTAL_LINE);
    }

    /**
     * Displays an error message with a Heisenberg-themed prefix.
     *
     * @param message The error message to display.
     */
    public void showError(String message) {
        printLine();
        System.out.println(INDENT + HeisenbergMessages.getErrorMessage());
        System.out.println(INDENT + "Error: " + message);
        printLine();
    }

    /**
     * Displays a confirmation message after a task is deleted.
     *
     * @param task The task that was deleted.
     * @param count The number of tasks remaining in the list.
     */
    public void showDeleted(Task task, int count) {
        printLine();
        System.out.println(INDENT + "Jesse, I've removed this task:");
        System.out.println(INDENT + "  " + task);
        System.out.println(INDENT + "Now you have " + count + " tasks in the list.");
        printLine();
    }

    /**
     * Displays a confirmation message after a task is added.
     *
     * @param task The task that was added.
     * @param count The total number of tasks now in the list.
     */
    public void showAdded(Task task, int count) {
        printLine();
        System.out.println(INDENT + HeisenbergMessages.getAddMessage());
        System.out.println(INDENT + "  " + task);
        System.out.println(INDENT + "Now you have " + count + " tasks in the list.");
        printLine();
    }

    /**
     * Displays a confirmation message after a task is marked as done.
     *
     * @param task The task that was marked.
     */
    public void showMarked(Task task) {
        printLine();
        System.out.println(INDENT + HeisenbergMessages.getMarkMessage());
        System.out.println(INDENT + "  " + task);
        printLine();
    }

    /**
     * Displays a confirmation message after a task is marked as not done.
     *
     * @param task The task that was unmarked.
     */
    public void showUnmarked(Task task) {
        printLine();
        System.out.println(INDENT + HeisenbergMessages.getUnmarkMessage());
        System.out.println(INDENT + "  " + task);
        printLine();
    }

    /**
     * Displays all tasks in the task list, or a message if the list is empty.
     *
     * @param taskList The task list to display.
     */
    public void showList(TaskList taskList) {
        printLine();
        if (taskList.getSize() == 0) {
            System.out.println(INDENT + "There's nothing in our to-do list, Jesse.");
        } else {
            System.out.println(INDENT + "Jesse here is our to-do list:");
            for (int i = 0; i < taskList.getSize(); i++) {
                System.out.println(INDENT + (i + 1) + "." + taskList.getTask(i));
            }
        }
        printLine();
    }

    /**
     * Displays the results of a find command, or a message if no tasks matched.
     *
     * @param results The TaskList containing matching tasks.
     */
    public void showFound(TaskList results) {
        printLine();
        if (results.getSize() == 0) {
            System.out.println(INDENT + "No matching tasks found. Maybe try cooking up a different keyword.");
        } else {
            System.out.println(INDENT + "Jesse, here are the matching tasks:");
            for (int i = 0; i < results.getSize(); i++) {
                System.out.println(INDENT + (i + 1) + "." + results.getTask(i));
            }
        }
        printLine();
    }
}