package Process;

import Exception.AtlasException;

import Datatype.Task;

import static Dialogue.Response.printCurrentList;

public class Parse {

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
        default:
            System.out.println("Sorry I do not have that command, please try another.");

        }
    }
}
