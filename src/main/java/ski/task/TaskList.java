package ski.task;

import java.util.ArrayList;

import ski.ui.Ui;


public class TaskList {

    public TaskList() {

    }

    /** Adds task to current list */
    public void addTask(ArrayList<Task> tasks, Task newTask, Ui ui) {
        for (Task task : tasks) {
            if (task.equals(newTask)) {
                ui.showAddRequestFailedMessage(newTask);
                return;
            }
        }

        tasks.add(newTask);
        ui.showAddRequestSuccessfulMessage(newTask);
    }

    /** Deletes task from list*/
    public void deleteTask(ArrayList<Task> tasks, Task task, Ui ui) {
        String description = task.getDescription();
        int listNum = tasks.indexOf(task) + 1;

        tasks.remove(task);
        ui.showDeleteRequestSuccessfulMessage(listNum, description);
    }

    /** Updates task status accordingly to user's request of 'mark' or 'unmark' */
    public void changeTaskStatus(ArrayList<Task> tasks, Task task, boolean status, Ui ui) {
        int listNum = tasks.indexOf(task) + 1;
        if (task.isDone() == status) {
            ui.showChangeTaskStatusRequestFailedMessage(listNum, task, status);
            return;
        }

        task.setDone(status);
        ui.showChangeTaskStatusRequestSuccessfulMessage(listNum, task, status);
    }

    /** Prints current list of tasks */
    public void showList(ArrayList<Task> tasks, Ui ui) {
        if (tasks.isEmpty()) {
            ui.showListRequestEmptyMessage();
            return;
        }

        ui.showListRequestSuccessfulMessage(tasks);
    }
}
