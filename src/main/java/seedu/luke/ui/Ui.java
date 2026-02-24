package seedu.luke.ui;

import java.util.ArrayList;
import java.util.Scanner;

import seedu.luke.task.Task;
import seedu.luke.task.TaskList;

public class Ui {
    private static final String LINE =
            "    ________________________________________________________";
    private static final String SPACE = "    ";

    private final Scanner in;

    public Ui() {
        this.in = new Scanner(System.in);
    }

    public String readCommand() {
        return in.nextLine().trim();
    }

    public void showWelcome() {
        AsciiName.printBigName("Luke");
        System.out.println(LINE);
        System.out.println(SPACE + "Hello! I'm Luke");
        System.out.println(SPACE + "What can I do for you?");
        System.out.println(LINE);
    }

    public void showBye() {
        System.out.println(LINE);
        System.out.println(SPACE + " Bye. Hope to see you again soon!");
        System.out.println(LINE);
    }

    public void showError(String message) {
        System.out.println(LINE);
        System.out.println(SPACE + "  " + message);
        System.out.println(LINE);
    }

    public void showAdded(Task task, int size) {
        System.out.println(LINE);
        System.out.println(SPACE + " Got it. I've added this task: ");
        System.out.println(SPACE + "   " + task);
        System.out.println(SPACE + " Now you have " + size + " tasks in the list");
        System.out.println(LINE);
    }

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

    public void showMarked(Task task) {
        System.out.println(LINE);
        System.out.println(SPACE + " Nice! I've marked this task as done:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    public void showUnmarked(Task task) {
        System.out.println(LINE);
        System.out.println(SPACE + " OK! I've marked this task as not done yet:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    public void showDeleted(Task removedTask, int size) {
        System.out.println(LINE);
        System.out.println(SPACE + " Noted. I've removed this task:");
        System.out.println(SPACE + "   " + removedTask);
        System.out.println(SPACE + " Now you have " + size + " tasks in the list.");
        System.out.println(LINE);
    }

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
}