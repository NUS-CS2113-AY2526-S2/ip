package ski.task;

import java.util.ArrayList;

import ski.ui.Ui;


public class TaskList {
    private ArrayList<Task> tasks;

    public TaskList(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    /** Adds task to current list */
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

    /** Deletes task from list*/
    public void deleteTask(Task task, Ui ui) {
        String description = task.getDescription();
        int listNum = tasks.indexOf(task) + 1;

        tasks.remove(task);
        ui.showDeleteRequestSuccessfulMessage(listNum, description);
    }

    /** Updates task status accordingly to user's request of 'mark' or 'unmark' */
    public void changeTaskStatus(Task task, boolean status, Ui ui) {
        int listNum = tasks.indexOf(task) + 1;
        if (task.isDone() == status) {
            ui.showChangeTaskStatusRequestFailedMessage(listNum, task, status);
            return;
        }

        task.setDone(status);
        ui.showChangeTaskStatusRequestSuccessfulMessage(listNum, task, status);
    }

    public void findTask(String keyword, Ui ui) {
        ArrayList<Task> matchingTasks = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getDescription().contains(keyword)) {
                matchingTasks.add(task);
            }
        }

        if (matchingTasks.isEmpty()) {
            ui.showFindRequestFailedMessage();
        } else {
            ui.showFindRequestSuccessfulMessage(matchingTasks);
        }
    }


    /** Prints current list of tasks */
    public void showList(Ui ui) {
        if (tasks.isEmpty()) {
            ui.showListRequestEmptyMessage();
            return;
        }

        ui.showListRequestSuccessfulMessage(tasks);
    }
}
