package Duke;

import java.util.ArrayList;

/**
 * Represents a list of tasks and provides operations
 * to manage tasks such as adding, deleting, retrieving,
 * and searching tasks.
 */
public class TaskList {

    private ArrayList<Task> tasks;

    public TaskList() {
        tasks = new ArrayList<>();
    }

    public TaskList(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    /**
     * Adds a task to the task list.
     *
     * @param task the task to be added
     */
    public void add(Task task) {
        tasks.add(task);
    }

    /**
     * Removes a task from the list at the specified index.
     *
     * @param index index of the task to remove
     * @return the removed task
     */
    public Task delete(int index) {
        return tasks.remove(index);
    }

    /**
     * Retrieves a task from the list.
     *
     * @param index index of the task
     * @return the task at the specified index
     */
    public Task get(int index) {
        return tasks.get(index);
    }

    /**
     * Returns the number of tasks currently stored.
     *
     * @return total number of tasks
     */
    public int size() {
        return tasks.size();
    }

    /**
     * Returns the internal list of tasks.
     *
     * @return list containing all tasks
     */
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    /**
     * Searches for tasks that contain the given keyword
     * in their description.
     *
     * @param keyword keyword used to search tasks
     * @return list of tasks that contain the keyword
     */
    public ArrayList<Task> find(String keyword) {
        ArrayList<Task> matches = new ArrayList<>();
        keyword = keyword.trim().toLowerCase();

        for (Task t : tasks) {
            if (t.description.toLowerCase().contains(keyword)) {
                matches.add(t);
            }
        }
        return matches;
    }
}