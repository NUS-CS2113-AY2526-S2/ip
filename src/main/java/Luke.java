import java.util.ArrayList;
import java.util.Scanner;

public class Luke {
    public static final int UNMARK_INDEX = 7;
    public static final int MARK_INDEX = 5;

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
            String input = in.nextLine().trim();
            String command = input.split(" ")[0];

            switch (command) {
            case "bye":
                executeBye();
                return;
            case "list":
                executeList(tasks);
                continue;
            case "mark":
                executeMark(input, tasks);
                continue;
            case "unmark":
                executeUnmark(input, tasks);
                continue;
            case "todo": {
                Task t = parseTodo(input);
                tasks.add(t);
                executeAddedResponse(t, tasks.size());
                continue;
            }
            case "deadline": {
                Task t = parseDeadline(input);
                tasks.add(t);
                executeAddedResponse(t, tasks.size());
                continue;
            }
            case "event": {
                Task t = parseEvent(input);
                tasks.add(t);
                executeAddedResponse(t, tasks.size());
                continue;
            }
            default:
                System.out.println("    Sorry, I don't understand that command.");
            }
        }

    }

    private static void executeAddedResponse(Task task, int size) {
        System.out.println(LINE);
        System.out.println(SPACE + " Got it. I've added this task: ");
        System.out.println(SPACE + "   " + task);
        System.out.println(SPACE + " Now you have " + size + " tasks in the list");
        System.out.println(LINE);
    }

    private static void executeUnmark(String input, ArrayList<Task> tasks) {
        int taskNumber = Integer.parseInt(input.substring(UNMARK_INDEX));
        Task task = tasks.get(taskNumber - 1);
        task.unmarkDone();


        System.out.println(LINE);
        System.out.println(SPACE + " OK! I've marked this task as not done yet:");
        System.out.println(SPACE + "   " + task);
        System.out.println(LINE);
    }

    private static void executeMark(String input, ArrayList<Task> tasks) {
        int taskNumber = Integer.parseInt(input.substring(MARK_INDEX));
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
        if (tasks.isEmpty()) {
            System.out.println(SPACE + "Your list is empty");
        } else {
            System.out.println(SPACE + " Here are the tasks in your list:");
            int index = 1;
            for (Task task : tasks) {
                System.out.println(SPACE + " " + index + ". " + task);
                index++;
            }
        }
        System.out.println(LINE);
    }

    private static void executeBye() {
        System.out.println(LINE);
        System.out.println(SPACE + " Bye. Hope to see you again soon!");
        System.out.println(LINE);
    }

    private static Task parseEvent(String input) {
        String rest = input.substring("event".length()).trim();

        String[] parts = rest.split(" /from | /to ");

        String description = parts[0].trim();
        String from = parts[1].trim();
        String to = parts[2].trim();

        return new Event(description, from, to);
    }

    private static Task parseTodo(String input) {
        String description = input.substring("todo".length()).trim();
        return new Todo(description);
    }

    private static Task parseDeadline(String input) {
        String rest = input.substring("deadline".length()).trim();
        String[] parts = rest.split(" /by ", 2);

        String description = parts[0].trim();
        String by = parts[1].trim();

        return new Deadline(description, by);
    }
}
