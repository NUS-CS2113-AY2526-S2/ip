package seedu.luke.ui;

import java.util.ArrayList;
import java.util.Scanner;

import seedu.luke.task.Task;
import seedu.luke.task.TaskList;

/**
 * Handles all interactions between the application and the user.
 * Responsible for reading user input and displaying messages.
 */
public class Ui {
    /**
     * Divider line used for UI formatting.
     */
    private static final String LINE =
            "    ________________________________________________________";

    /**
     * Leading spacing used for output alignment.
     */
    private static final String SPACE = "    ";

    /**
     * Scanner used to read user input.
     */
    private final Scanner in;

    /**
     * Creates a UI object that reads input from standard input.
     */
    public Ui() {
        this.in = new Scanner(System.in);
    }

    /**
     * Reads a command entered by the user.
     *
     * @return Trimmed user input string.
     */
    public String readCommand() {
        return in.nextLine().trim();
    }

    /**
     * Displays the welcome message when the application starts.
     */
    public void showWelcome() {
        AsciiName.printBigName("Luke");
        System.out.println(LINE);
        System.out.println(SPACE + "Hello! I'm Luke");
        System.out.println(SPACE + "What can I do for you?");
        System.out.println(LINE);
    }

    /**
     * Displays the farewell message when the application exits.
     */
    public void showBye() {
        System.out.println(LINE);
        System.out.println(SPACE + " Bye. Hope to see you again soon!");
        System.out.println(LINE);
    }

    /**
     * Displays confirmation after a task has been added.
     *
     * @param task Added task.
     * @param size Updated number of tasks.
     */
    public void showAdded(Task task, int size) {
        System.out.println(LINE);
        System.out.println(SPACE + " Got it. I've added this task: ");
        System.out.println(SPACE + "   " + task);
        if (size != 0) {
            System.out.println(SPACE + " Now you have " + size + " tasks in the list");
        } else {
            System.out.println(SPACE + "  There is no tasks in the list");
        }
        System.out.println(LINE);
    }

    /**
     * Displays all tasks in the task list.
     *
     * @param tasks Current task list.
     */
    public void showList(TaskList tasks) {
        System.out.println(LINE);
        if (tasks.isEmpty()) {
            System.out.println(SPACE + "Your list is empty");
        } else {
            System.out.println(SPACE + " Here are the tasks in your list:");
            int index = 1;
            for (Task task : tasks.asList()) {
                System.out.println(SPACE + " " + index + ". " + task);
                index++;
            }
        }
        System.out.println(LINE);
    }

    /**
     * Displays confirmation that a task has been marked as done.
     *
     * @param task Task marked as completed.
     */
    public void showMarked(Task task) {
        System.out.println(LINE);
        System.out.println(SPACE + " Nice! I've marked this task as done:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    /**
     * Displays confirmation that a task has been unmarked.
     *
     * @param task Task marked as not completed.
     */
    public void showUnmarked(Task task) {
        System.out.println(LINE);
        System.out.println(SPACE + " OK! I've marked this task as not done yet:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    /**
     * Displays confirmation that a task has been deleted.
     *
     * @param removedTask Task removed from the list.
     * @param size        Updated task count.
     */
    public void showDeleted(Task removedTask, int size) {
        System.out.println(LINE);
        System.out.println(SPACE + " Noted. I've removed this task:");
        System.out.println(SPACE + "   " + removedTask);
        if (size != 0) {
            System.out.println(SPACE + " Now you have " + size + " tasks in the list");
        } else {
            System.out.println(SPACE + "  There is no tasks in the list");
        }
        System.out.println(LINE);
    }

    /**
     * Displays tasks matching a search keyword.
     *
     * @param matches List of matching tasks.
     */
    public void showFindResults(ArrayList<Task> matches) {
        System.out.println(LINE);

        if (matches.isEmpty()) {
            System.out.println(SPACE + " OOPS!!! Nothing is matched here");
        } else {
            System.out.println(SPACE + " Here are the matching tasks in your list:");
            for (int i = 0; i < matches.size(); i++) {
                System.out.println(SPACE + " " + (i + 1) + "." + matches.get(i));
            }
        }

        System.out.println(LINE);
    }

    /**
     * Displays an error message to the user.
     *
     * @param message Error message to display.
     */
    public void showError(String message) {
        System.out.println(LINE);
        System.out.println(SPACE + "  " + message);
        System.out.println(LINE);
    }
}