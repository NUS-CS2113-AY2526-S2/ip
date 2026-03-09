package Duke;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles all interactions with the user through the console.
 *
 * Responsible for displaying messages, showing task lists,
 * and reading user input commands.
 */
public class Ui {

    private static final String LINE = "-------------------------------------------";
    private Scanner scan;

    public Ui() {
        scan = new Scanner(System.in);
    }
    public void close(){
        scan.close();
    }

    public void showWelcome() {
        System.out.println(LINE);
        System.out.println("Hello! I'm Duke.DuDu");
        System.out.println("What can I do for you?");
        System.out.println(LINE);
    }

    /**
     * Reads a command entered by the user.
     *
     * @return the user input command
     */
    public String readCommand() {
        return scan.nextLine();
    }

    public void showLine() {
        System.out.println(LINE);
    }

    public void exitCommand(){
        System.out.println("Bye. Hope to see you again soon!");
    }

    /**
     * Displays all tasks currently stored in the task list.
     *
     * @param tasks list of tasks to display
     */
    public void showTaskList(ArrayList<Task> tasks) {
        showLine();
        System.out.println("Here are the tasks in your list:");

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + "." + tasks.get(i));
        }

        showLine();
    }

    /**
     * Displays confirmation that a task has been added.
     *
     * @param task the task that was added
     * @param totalTasks total number of tasks after addition
     */
    public void showAddTask(Task task, int totalTasks) {
        System.out.println("Got it. I've added this task:");
        System.out.println("  " + task);
        System.out.println("Now you have " + totalTasks + " tasks in the list.");
    }

    /**
     * Displays confirmation that a task has been deleted.
     *
     * @param task the removed task
     * @param totalTasks remaining number of tasks
     */
    public void showDeleteTask(Task task, int totalTasks) {
        System.out.println("Noted. I've removed this task:");
        System.out.println("  " + task);
        System.out.println("Now you have " + totalTasks + " tasks in the list.");
    }

    /**
     * Displays confirmation that a task has been marked as done.
     *
     * @param task the task that was marked
     */
    public void showMark(Task task) {
        System.out.println("Nice! I've marked this task as done:");
        System.out.println("  " + task);
    }

    /**
     * Displays confirmation that a task has been marked as not done.
     *
     * @param task the task that was updated
     */
    public void showUnmark(Task task) {
        System.out.println("OK, I've marked this task as not done yet:");
        System.out.println("  " + task);
    }

    public void showError(String message) {
        System.out.println(message);
    }

    /**
     * Displays tasks that match the search keyword.
     *
     * @param matches list of matching tasks
     */
    public void showFindResults(ArrayList<Task> matches) {
        showLine();
        System.out.println("Here are the matching tasks in your list:");

        if (matches.isEmpty()) {
            System.out.println("No matching tasks found.");
        } else {
            for (int i = 0; i < matches.size(); i++) {
                System.out.println((i + 1) + "." + matches.get(i));
            }
        }

        showLine();
    }

}