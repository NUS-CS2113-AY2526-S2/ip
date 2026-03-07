package Process;

import java.util.*;

import Datatype.Deadline;
import Datatype.Events;
import Datatype.Task;
import Datatype.Todo;

/**
 * Represents a list of tasks and provides methods to manage them.
 * Supports adding, deleting, marking, unmarking, and searching tasks.
 *
 *
 */

public class TaskList {
    private final List<Task> list;

    public TaskList() {
        list = new ArrayList<>();
    }

    public void addTodo(String input) {
        list.add(new Todo(input));
        System.out.println("Todo Added: " + list.get(list.size() - 1).toString());
    }

    public void addEvent(String input){
        String[] events = input.split("/");
        list.add(new Events(events[0].trim(), events[1], events[2]));
        System.out.println("Event Added: " + list.get(list.size() - 1).toString());

    }
    public void addDeadline(String input){
        String[] deadlines = input.split("/");
        list.add(new Deadline(deadlines[0].trim(), deadlines[1]));
        System.out.println("Deadline Added: " + list.get(list.size() - 1).toString());
    }
    public void deleteTask(Integer index){
        System.out.println("Noted I've removed this task: " + list.get(index - 1));
        list.remove(index - 1);
    }

    public void findTask(String input){
        int count = 0;
        for (Task task : list){
            count += 1;
            if(Objects.equals(task.getDescription(), input)){
                System.out.println(count + ". " + task);
            }
        }
    }

    public List<Task> getList(){
        return list;
    }

    public void mark(Integer index){
        list.get(index-1).markAsDone();
        System.out.println(list.get(index-1) + " has been marked!");

    }
    public void unmark(Integer index){
        list.get(index-1).unmarkAsDone();
    }
}
