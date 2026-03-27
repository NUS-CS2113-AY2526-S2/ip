package Process;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import Datatype.Deadline;
import Datatype.Events;
import Datatype.Task;
import Datatype.Todo;

/**
 * Handles loading and saving task data from and to a local file.
 * Ensures persistence of tasks between program runs.
 */

public class Storage {
    File dFile = new File("data/datafile.txt");


    public Storage(){
    }

    /**
     * Loads saved task data from file into the given task list.
     * Creates the data file if it does not exist.
     *
     * @param tasklist TaskList object to populate with stored tasks, tasklist object taken from parse.
     */

    public void loadData(TaskList tasklist) {
        try {

            if (!dFile.exists()) {
                System.out.println("Creating data file...");
                dFile.getParentFile().mkdirs(); // create folder if needed
                dFile.createNewFile();
            } else {
                System.out.println("Loading data file...");
            }

            Scanner fileScanner = new Scanner(dFile);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(" \\| ");

                String type = parts[0];
                boolean isDone = parts[1].equals("1");

                if (type.equals("T")) {
                    Todo t = new Todo(parts[2]);
                    if (isDone) t.markAsDone();
                    tasklist.getList().add(t);
                }
                else if (type.equals("D")) {
                    Deadline d = new Deadline(parts[2], "i " + parts[3]);
                    if (isDone) d.markAsDone();
                    tasklist.getList().add(d);
                }
                else if (type.equals("E")) {
                    Events e = new Events(parts[2], "i " + parts[3], "i "+ parts[4]);
                    if (isDone) e.markAsDone();
                    tasklist.getList().add(e);
                }
            }

            fileScanner.close();

        } catch (IOException e) {
            System.out.println("Error loading saved data.");
        }
    }

    /**
     * Saves all tasks from the given task list into the data file. Saves every loop, regardless
     * of list has been edited.
     *
     * @param tasklist TaskList containing tasks to be saved.
     */

    public void saveData(TaskList tasklist) {
        try {
            FileWriter fw = new FileWriter(dFile);

            for (Task t : tasklist.getList()) {
                fw.write(t.toFileFormat() + "\n");
            }

            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }
}
