import java.util.Scanner;

public class Luke {
    public static void main(String[] args) {
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);

        System.out.println("What can I do for you");

        Scanner in = new Scanner(System.in);

        while(true){
            String line = in.nextLine();
            if (line.equals("bye")){
                break;
            }
            System.out.println(line);
        }

        System.out.println("Bye. Hope to see you again soon!");
    }
}
