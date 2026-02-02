import java.util.ArrayList;
import java.util.Scanner;

public class Luke {
    private static final String LINE =
            "____________________________________________________________";

    public static void main(String[] args) {
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);

        Scanner in = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();

        System.out.println(LINE);
        System.out.println("Hello! I'm Luke");
        System.out.println("What can I do for you?");
        System.out.println(LINE);

        while (true) {
            String input = in.nextLine();

            if (input.equals("bye")) {
                System.out.println(LINE);
                System.out.println(" Bye. Hope to see you again soon!");
                System.out.println(LINE);
                break;
            }

            if (input.equals("list")) {
                System.out.println(LINE);
                int index = 1;
                for (Task task : tasks) {
                    System.out.println(" " + index + ". " + task);
                    index++;
                }
                System.out.println(LINE);
                continue;
            }

            if (input.startsWith("mark ")) {
                int taskNumber = Integer.parseInt(input.substring(5));
                Task task = tasks.get(taskNumber - 1);
                task.markDone();

                System.out.println(LINE);
                System.out.println(" Nice! I've marked this task as done:");
                System.out.println("   " + task);
                System.out.println(LINE);
                continue;
            }

            if (input.startsWith("unmark ")) {
                int taskNumber = Integer.parseInt(input.substring(7));
                Task task = tasks.get(taskNumber - 1);
                task.unmarkDone();

                System.out.println(LINE);
                System.out.println(" OK! I've marked this task as not done yet:");
                System.out.println("   " + task);
                System.out.println(LINE);
                continue;
            }

            Task task = new Task(input);
            tasks.add(task); // add task
            System.out.println(LINE);
            System.out.println(" added:  " + input);
            System.out.println(LINE);
        }


    }
}
