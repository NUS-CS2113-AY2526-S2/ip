package ski.task;

import java.util.ArrayList;

import ski.ui.Ui;

/**
 * Represents tasks list and handles adding, deleting, marking, unmarking, finding and listing of
 * tasks in tasks list.
 * */
public class TaskList {
    private ArrayList<Task> tasks;

    /**
     * Constructor that initializes TaskList object with the attribute 'tasks'.
     *
     * @param tasks ArrayList of tasks.
     */
    public TaskList(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    /**
     * @return ArrayList of tasks.
     * */
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    /**
     * Checks if task is already in list, else adds task to current list.
     *
     * @param newTask Task to be added to tasks list.
     * @param ui Ui object to show user if task already exists in tasks list or is added successfully.
     * */
    public void addTask(Task newTask, Ui ui) {
        for (Task task : tasks) {
            if (task.equals(newTask)) {
                ui.showAddRequestFailedMessage(newTask);
                return;
            }
        }

        tasks.add(newTask);
        ui.showAddRequestSuccessfulMessage(newTask);
    }

    /**
     * Deletes task from tasks list.
     *
     * @param task Task to be deleted from tasks list.
     * @param ui Ui object to show to user that task has successfully been deleted from tasks list.
     * */
    public void deleteTask(Task task, Ui ui) {
        String description = task.getDescription();
        int listNum = tasks.indexOf(task) + 1;

        tasks.remove(task);
        ui.showDeleteRequestSuccessfulMessage(listNum, description);
    }

    /**
     * Updates task status accordingly to user's request of 'mark' or 'unmark'.
     *
     * @param task Task to be marked/unmarked in tasks list.
     * @param status Status that the task should be updated to.
     * @param ui Ui object to show user if task status is updated successfully or was previously updated.
     * */
    public void changeTaskStatus(Task task, boolean status, Ui ui) {
        int listNum = tasks.indexOf(task) + 1;
        if (task.isDone() == status) {
            ui.showChangeTaskStatusRequestFailedMessage(listNum, task, status);
            return;
        }

        task.setDone(status);
        ui.showChangeTaskStatusRequestSuccessfulMessage(listNum, task, status);
    }

    /**
     * Finds task by searching keyword/s from user input in task descriptions.
     *
     * @param keyword Keyword/s from user input to search in task descriptions of current list.
     * @param ui Ui object to show user if any task descriptions matched keyword/s.
     * */
    public void findTask(String keyword, Ui ui) {
        ArrayList<Task> matchingTasks = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getDescription().contains(keyword)) {
                matchingTasks.add(task);
            }
        }

        if (matchingTasks.isEmpty()) {
            ui.showFindRequestFailedMessage();
            return;
        }

        ui.showFindRequestSuccessfulMessage(matchingTasks);
    }

    /**
     * Prints current tasks list.
     *
     * @param ui Ui object to show user if current tasks list is empty, else shows current tasks list.
     * */
    public void showList(Ui ui) {
        if (tasks.isEmpty()) {
            ui.showListRequestEmptyMessage();
            return;
        }

        ui.showListRequestSuccessfulMessage(tasks);
    }
}
