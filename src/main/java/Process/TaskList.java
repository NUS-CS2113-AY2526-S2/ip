package Process;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

import Datatype.Deadline;
import Datatype.Events;
import Datatype.Task;
import Datatype.Todo;
import Exception.AtlasException;

/**
 * Represents a list of tasks and provides methods to manage them.
 * Supports adding, deleting, marking, unmarking, and searching tasks.
 *
 *
 */

public class TaskList {
    private final List<Task> list;

    /**
     * Constructs an empty TaskList.
     */

    public TaskList() {
        list = new ArrayList<>();
    }

    /**
     * Adds a Todo task to the list.
     *
     * @param input Description of the todo task.
     */

    public void addTodo(String input) {
        list.add(new Todo(input));
        System.out.println("Todo Added: " + list.get(list.size() - 1).toString());
    }

    /**
     * Adds an Event task to the list. Throws and catch error if user forgets to input all the fields.
     *
     * @param input Raw input string containing event details.
     */


    public void addEvent(String input) throws AtlasException {
        String[] events = input.split("/");
        if (events.length != 3){
            throw new AtlasException("Please follow the events format: <desc> /from <from> /to <to>");
        }
        try {
            list.add(new Events(events[0].trim(), events[1], events[2]));
        } catch (IndexOutOfBoundsException e){
            throw new AtlasException("Please follow the events format: <desc> /from <from> /to <to>");
        }

        System.out.println("Event Added: " + list.get(list.size() - 1).toString());

    }

    /**
     * Adds a Deadline task to the list. Throws and catch error if user forgets to input all the fields.
     *
     * @param input Raw input string containing deadline details.
     */

    public void addDeadline(String input) throws AtlasException {
        String[] deadlines = input.split("/");
        if (deadlines.length != 2){
            throw new AtlasException("Please follow the deadline format: <desc> /by <by>");
        }
        try {
            list.add(new Deadline(deadlines[0].trim(), deadlines[1]));
        } catch (IndexOutOfBoundsException e){
            throw new AtlasException("It seems you have missed out when the deadline is due.");
        }
        System.out.println("Deadline Added: " + list.get(list.size() - 1).toString());
    }

    /**
     * Deletes the task at the specified index.
     *
     * @param index One-based index of the task to delete.
     */

    public void deleteTask(Integer index) {
        System.out.println("Noted I've removed this task: " + list.get(index - 1));
        list.remove(index - 1);
    }

    /**
     * Finds and prints tasks with descriptions matching the given input.
     *
     * @param input Description to search for.
     */

    public void findTask(String input) {
        int count = 0;
        for (Task task : list){
            count += 1;
            if(Objects.equals(task.getDescription(), input)){
                System.out.println(count + ". " + task);
            }
        }
    }

    /**
     * Returns the internal list of tasks.
     *
     * @return List of tasks.
     */

    public List<Task> getList() {
        return list;
    }
    /**
     * Marks a task as done.
     *
     * @param index Index of the task.
     */
    public void mark(Integer index) {
        list.get(index-1).markAsDone();
    }
    /**
     * Unmarks a task as done.
     *
     * @param index Index of the task.
     */
    public void unmark(Integer index) {
        list.get(index-1).unmarkAsDone();
    }

    /**
     * Prints the list of commands and their formats.
     *
     */

    public static void printHelp() {
        System.out.println("====================================");
        System.out.println("🌿 Atlas Help Guide 🌿");
        System.out.println("====================================");

        System.out.println("todo <desc>: adds a simple activity into the list.");
        System.out.println("deadline <desc> /by <time>: adds an activity with a deadline.");
        System.out.println("event <desc> /from <start> /to <end>: adds an activity with a start and end.");
        System.out.println("list: list all items in the list.");
        System.out.println("delete <index>: deletes an activity at the corresponding index, used list to find index");
        System.out.println("mark <index>: marks an activity at corresponding index.");
        System.out.println("unmark <index>: unmarks an activity at corresponding index.");
        System.out.println("find <keyword>: finds all activity which share" +
                " the same description as the keyword and its index.");
        System.out.println("bye: exits program :(");

        System.out.println("====================================");
    }
}
