import java.util.Scanner;
import java.util.ArrayList;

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
        ArrayList<String> tasks = new ArrayList<>();

        System.out.println(LINE);
        System.out.println("Hello! I'm Luke");
        System.out.println("What can I do for you?");
        System.out.println(LINE);

        while(true){
            String input = in.nextLine();

            if (input.equals("bye")){
                System.out.println(LINE);
                System.out.println(" Bye. Hope to see you again soon!");
                System.out.println(LINE);
                break;
            }

            if(input.equals("list")){
                System.out.println(LINE);
                int index = 1;
                for (String task: tasks){
                    System.out.println(" " + index + ". " + task);
                    index++;
                }
                System.out.println(LINE);
                continue;
            }

            tasks.add(input); // add task
            System.out.println(LINE);
            System.out.println(" added:  " + input);
            System.out.println(LINE);
        }


    }
}
