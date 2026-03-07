package Process;

/**
 * Parses user input and executes the corresponding command on the task list.
 * Supports commands such as todo, event, deadline, delete, list, find, mark, and unmark.
 */

import Exception.AtlasException;

import Datatype.Task;

import static Dialogue.ui.printCurrentList;

public class Parse {

    /**
     * Parses a user input string and performs the corresponding action on the task list. Catches error
     * in user input here. Such as unknown commands or insufficient information given after a command.
     *
     * @param input Raw user input string with the cmd filtered out alr.
     * @param list  TaskList object containing all current tasks shared throughout.
     * @throws AtlasException If command format is invalid.
     */

    public static void parseInput (String input, TaskList list) throws AtlasException {
        String[] parts;
        parts = input.split(" ", 2);
        String cmd = "";
        String args= "";
        try{
            cmd = parts[0].trim();
            if (cmd.matches("find|todo|event|deadline|delete|mark|unmark")) args = parts[1].trim();
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Your input is empty, please try again.");
        }
        switch (cmd) {
        case "todo":
            list.addTodo(args);
            printCurrentList(list);
            break;
        case "event":
            list.addEvent(args);
            printCurrentList(list);
            break;
        case "deadline":
            list.addDeadline(args);
            printCurrentList(list);
            break;
        case "delete":
            list.deleteTask(Integer.parseInt(args));
            printCurrentList(list);
            break;
        case "list":
            int count = 0;
            System.out.println("Here are your tasks:");
            for (Task index : list.getList()){
                count += 1;
                System.out.println(count + ". " +index);
            }
            break;
        case "find":
            list.findTask(args);
            break;
        case "mark":
            list.mark(Integer.parseInt(args));
            break;
        case "unmark":
            list.unmark(Integer.parseInt(args));
            break;
        case "help":
            TaskList.printHelp();
            break;
        default:
            System.out.println("Sorry I do not have that command, please try another.");

        }
    }
}
