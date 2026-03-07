package Duke;

import java.util.ArrayList;
import java.util.Scanner;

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

    public String readCommand() {
        return scan.nextLine();
    }

    public void showLine() {
        System.out.println(LINE);
    }

    public void exitCommand(){
        System.out.println("Bye. Hope to see you again soon!");
    }

    public void showTaskList(ArrayList<Task> tasks) {
        showLine();
        System.out.println("Here are the tasks in your list:");

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + "." + tasks.get(i));
        }

        showLine();
    }

    public void showAddTask(Task task, int totalTasks) {
        System.out.println("Got it. I've added this task:");
        System.out.println("  " + task);
        System.out.println("Now you have " + totalTasks + " tasks in the list.");
    }

    public void showDeleteTask(Task task, int totalTasks) {
        System.out.println("Noted. I've removed this task:");
        System.out.println("  " + task);
        System.out.println("Now you have " + totalTasks + " tasks in the list.");
    }

    public void showMark(Task task) {
        System.out.println("Nice! I've marked this task as done:");
        System.out.println("  " + task);
    }

    public void showUnmark(Task task) {
        System.out.println("OK, I've marked this task as not done yet:");
        System.out.println("  " + task);
    }

    public void showError(String message) {
        System.out.println(message);
    }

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