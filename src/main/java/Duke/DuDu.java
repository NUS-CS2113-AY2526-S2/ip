/**
 * Entry point of the DuDu task management application.
 *
 * This class initializes the UI, loads stored tasks, and
 * continuously processes user commands until the user exits.
 */
package Duke;

import java.util.ArrayList;


public class DuDu {


    public static void main(String[] args) {


        Ui ui = new Ui();

        ui.showWelcome();

        ArrayList<Task> loadedTasks = new ArrayList<>();
        Storage.load(loadedTasks);
        TaskList tasks = new TaskList(loadedTasks);

        while (true) {
            try {
                String inData = ui.readCommand().trim();

                // bye
                if (inData.equalsIgnoreCase("bye")) {
                    ui.exitCommand();
                    ui.showLine();
                    break;
                }

                // list
                if (inData.equalsIgnoreCase("list")) {
                    ui.showTaskList(tasks.getTasks());
                    continue;
                }

                if (inData.toLowerCase().startsWith("find")) {
                    String remainder = inData.substring(4).trim();
                    if (remainder.isEmpty()) {
                        throw new DuDuException("Please provide a keyword to search for.");
                    }
                    ArrayList<Task> matches = tasks.find(remainder);
                    ui.showFindResults(matches);
                    continue;
                }



                // mark
                if (inData.startsWith("mark ")) {
                    int index = Integer.parseInt(inData.substring(5)) - 1;
                    if (index < 0 || index >= tasks.size()) {
                        throw new DuDuException("Task number does not exist.");
                    }
                    tasks.get(index).setDone(true);
                    Storage.save(tasks.getTasks());

                    ui.showLine();
                    ui.showMark(tasks.get(index));
                    ui.showLine();
                    continue;
                }

                // unmark
                if (inData.startsWith("unmark ")) {
                    int index = Integer.parseInt(inData.substring(7)) - 1;
                    if (index < 0 || index >= tasks.size()) {
                        throw new DuDuException("Task number does not exist.");
                    }
                    tasks.get(index).setDone(false);
                    Storage.save(tasks.getTasks());

                    ui.showLine();
                    ui.showUnmark(tasks.get(index));
                    ui.showLine();
                    continue;
                }

                //delete
                if (inData.startsWith("delete ")){
                    int index = Integer.parseInt(inData.substring(7)) - 1;
                    if (index < 0 || index >= tasks.size()) {
                        throw new DuDuException("Task number does not exist.");
                    }
                    Task removedTask=tasks.get(index);
                    tasks.delete(index);
                    Storage.save(tasks.getTasks());
                    ui.showLine();
                    ui.showDeleteTask(removedTask, tasks.size());
                    ui.showLine();
                    continue;
                }

                // add todo / deadline / event
                ui.showLine();

                if (inData.startsWith("todo ")) {
                    tasks.add(Parser.parseTodo(inData));

                } else if (inData.startsWith("deadline ")) {
                    tasks.add(Parser.parseDeadline(inData));

                } else if (inData.startsWith("event ")) {
                    tasks.add(Parser.parseEvent(inData));

                } else {
                    if (inData.equalsIgnoreCase("todo") || inData.equalsIgnoreCase("deadline") || inData.equalsIgnoreCase("event")) {
                        String msg = "Please add description for " + inData;
                        throw new DuDuException(msg);
                    }
                    else {
                        throw new DuDuException("Enter a valid command");
                    }
                }

                ui.showAddTask(tasks.get(tasks.size() - 1), tasks.size());
                Storage.save(tasks.getTasks());
                ui.showLine();
            }

            catch (DuDuException e) {
                ui.showLine();
                ui.showError(e.getMessage());
                ui.showLine();
            }
            catch (NumberFormatException e) {
                ui.showLine();
                ui.showError("Please enter a valid task number.");
                ui.showLine();
            }
        }
        ui.close();

    }

}
