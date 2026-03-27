package Dialogue;

import Process.TaskList;

public class ui {

    private static final String linebreak = "◆ ───────────────────────────── ◆";
    public static void printIntroduction(){
        String logo =
                "   ___  _______    ___    _____ \n"
                        + "  / _ |/_  __/ /   / _ |  / ___/ \n"
                        + " / __ | / / / /__ / __ |  \\__ \\  \n"
                        + "/_/ |_|/_/ /____//_/ |_| /____/  \n";
        System.out.println("Hello! I'm\n" + logo);
        System.out.println("What can I do for you? \n"
                + "Main Commands: \n"
                + "todo <activity>, deadline <activity> /by <date>, event <activity> /from <start> /to <end> \n"
                + "Input help for more commands!");
    }
    public static void printLinebreak() {
        System.out.println(linebreak);
    }
    public static void printExit() {
        System.out.println("Sad to see you leave. Goodbye!");
    }

    public static void printCurrentList(TaskList list) {
        System.out.println("You now have " + list.getList().size() + " tasks.");
    }

}
