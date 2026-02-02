import java.util.ArrayList;
import java.util.Scanner;

public class Luke {
    private static final String LINE =
            "    ________________________________________________________";
    private static final String SPACE =
            "    ";


    public static void main(String[] args) {
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);

        Scanner in = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();

        executeIntro();

        while (true) {
            String input = in.nextLine();

            if (input.equals("bye")) {
                executeBye();
                break;
            }

            if (input.equals("list")) {
                executeList(tasks);
                continue;
            }

            if (input.startsWith("mark ")) {
                executeMark(input, tasks);
                continue;
            }

            if (input.startsWith("unmark ")) {
                executeUnmark(input, tasks);
                continue;
            }

            Task task = new Task(input);
            tasks.add(task); // add task
            executeAddedResponse(input);
        }


    }

    private static void executeAddedResponse(String input) {
        System.out.println(LINE);
        System.out.println(SPACE + " added:  " + input);
        System.out.println(LINE);
    }

    private static void executeUnmark(String input, ArrayList<Task> tasks) {
        int taskNumber = Integer.parseInt(input.substring(7));
        Task task = tasks.get(taskNumber - 1);
        task.unmarkDone();

        System.out.println(LINE);
        System.out.println(SPACE + " OK! I've marked this task as not done yet:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    private static void executeMark(String input, ArrayList<Task> tasks) {
        int taskNumber = Integer.parseInt(input.substring(5));
        Task task = tasks.get(taskNumber - 1);
        task.markDone();

        System.out.println(LINE);
        System.out.println(SPACE + " Nice! I've marked this task as done:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    private static void executeIntro() {
        System.out.println(LINE);
        System.out.println(SPACE + "Hello! I'm Luke");
        System.out.println(SPACE + "What can I do for you?");
        System.out.println(LINE);
    }

    private static void executeList(ArrayList<Task> tasks) {
        System.out.println(LINE);
        System.out.println(SPACE + "Here are the tasks in your list:");
        int index = 1;
        for (Task task : tasks) {
            System.out.println(SPACE + index + ". " + task);
            index++;
        }
        System.out.println(LINE);
    }

    private static void executeBye() {
        System.out.println(LINE);
        System.out.println(SPACE + " Bye. Hope to see you again soon!");
        System.out.println(LINE);
    }
}
