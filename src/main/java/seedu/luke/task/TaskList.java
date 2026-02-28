package seedu.luke.task;

import java.util.ArrayList;

/**
 * Represents a collection of tasks managed by the application.
 * Provides operations for adding, removing, retrieving, and searching tasks.
 */
public class TaskList {

    /**
     * Internal list storing all tasks.
     */
    private final ArrayList<Task> tasks;

    /**
     * Creates an empty task list.
     */
    public TaskList() {
        this.tasks = new ArrayList<>();
    }

    /**
     * Creates a task list using an existing collection of tasks.
     *
     * @param tasks Initial tasks loaded from storage.
     */
    public TaskList(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    /**
     * Adds a task to the list.
     *
     * @param task Task to be added.
     */
    public void add(Task task) {
        tasks.add(task);
    }

    /**
     * Removes and returns the task at the specified index.
     *
     * @param index Index of task to remove.
     * @return Removed task.
     */
    public Task remove(int index) {
        return tasks.remove(index);
    }

    /**
     * Retrieves a task at the specified index.
     *
     * @param index Task index.
     * @return Task at the given index.
     */
    public Task get(int index) {
        return tasks.get(index);
    }

    /**
     * Returns the number of tasks in the list.
     *
     * @return Total task count.
     */
    public int size() {
        return tasks.size();
    }

    /**
     * Checks whether the task list is empty.
     *
     * @return True if no tasks exist.
     */
    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    /**
     * Returns the underlying task list.
     *
     * @return List of tasks.
     */
    public ArrayList<Task> asList() {
        return tasks;
    }

    /**
     * Finds all tasks whose descriptions contain the specified keyword.
     * The search is case-insensitive.
     *
     * @param keyword Keyword to search for.
     * @return List of matching tasks.
     */
    public ArrayList<Task> findByKeyword(String keyword) {
        ArrayList<Task> matches = new ArrayList<>();
        String key = keyword.trim().toLowerCase();

        for (Task t : tasks) {
            if (t.getDescription().toLowerCase().contains(key)) {
                matches.add(t);
            }
        }
        return matches;
    }
}