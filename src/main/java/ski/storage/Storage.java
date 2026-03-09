package ski.storage;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.Scanner;

import ski.task.Deadline;
import ski.task.Event;
import ski.task.Task;
import ski.task.TaskList;
import ski.task.ToDo;
import ski.ui.Ui;

/**
 * Represents an object that handles file operations.
 */
public class Storage {
    private static final String LINE_DIVIDER = "-----------------------------------------------------------------------";
    private static final String OPENING = LINE_DIVIDER + System.lineSeparator();
    private static final String CLOSING = System.lineSeparator() + LINE_DIVIDER + System.lineSeparator();
    private static final String TODO = "T";
    private static final String DEADLINE = "D";
    private static final String EVENT = "E";

    /**
     * Constructor that initializes Storage object.
     */
    public Storage() {
    }

    /**
     * Checks if directory/ies of file exists.
     *
     * @param filePath Path of file
     * @return True if directory/ies exists, false otherwise.
     */
    public boolean checkIfDirectoryExists(String filePath) {
        Path parentDir = getParentPath(filePath);
        if (parentDir != null) {
            boolean parentDirExists = Files.exists(parentDir);
            if (!parentDirExists) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks is file exists.
     *
     * @param filePath Path of file.
     * @return True if file exists, false otherwise.
     */
    public boolean checkIfFileExists(String filePath) {
        Path pathList = Paths.get(filePath);
        return Files.exists(pathList);
    }

    /**
     * Creates parent directory/ies of file if non-existent.
     *
     * @param filePath Path of file for which parent directory/ies are to be created.
     * @throws IOException If parent directory/ies failed to be created.
     */
    public void createDirectoryIfNotExists(String filePath) throws IOException {
        Path parentDir = getParentPath(filePath);
        if (parentDir != null) {
            boolean parentDirExists = Files.exists(parentDir);
            if (!parentDirExists) {
                Files.createDirectories(parentDir);
                System.out.println(parentDir +  " not found, created " + parentDir + CLOSING);
            }
        } else {
            System.out.println(OPENING + "Path does not have a parent." + CLOSING);
        }
    }

    /**
     * Returns path of parent directory/ies of file.
     *
     * @param filePath Path of file.
     * @return Path of parent directory/ies of file.
     */
    public Path getParentPath(String filePath) {
        Path pathList = Paths.get(filePath);
        return pathList.getParent();
    }

    /**
     * Creates file if it does not exist.
     *
     * @param filePath Path of file to be created.
     * @throws IOException If file failed to be created.
     */
    public void createFileIfNotExists(String filePath) throws IOException {
        Path pathList = Paths.get(filePath);
            Files.createFile(pathList);
            System.out.println(filePath + " not found, created " + filePath + CLOSING);
    }

    /**
     * Copies contents of file to another file.
     *
     * @param sourceFile Path of file to copy the contents from.
     * @param destinationFile Path of file to copy the contents to.
     * @throws IOException If copying of contents from file fails.
     */
    public void copyFileToAnotherFile(String sourceFile, String destinationFile) throws IOException {
        Path pathSource = Paths.get(sourceFile);
        Path pathDestination = Paths.get(destinationFile);
        Files.copy(pathSource, pathDestination, REPLACE_EXISTING);
    }

    /**
     * Prints file contents to terminal to show user.
     *
     * @param filePath Path of file to print contents from.
     * @param taskList TaskList object.
     * @param ui Ui object, that is passed into showList() method of taskList object, to show tasks list
     *           to user.
     * @throws FileNotFoundException If file to print contents from does not exist.
     */
    public void printFileContents(String filePath, TaskList taskList, Ui ui) throws FileNotFoundException {
        File f = new File(filePath);
        Scanner s = new Scanner(f);
        while (s.hasNext()) {
            String[] details = s.nextLine().split("\\|");
            String type = details[0].trim();
            String status = details[1].trim();
            String description = details[2].trim();
            Task task = new Task(description);
            switch (type) {
            case TODO:
                task = new ToDo(description);
                break;
            case DEADLINE:
                String by = details[3].trim();
                task = new Deadline(description, by);
                break;
            case EVENT:
                String from = details[3].trim();
                String to = details[4].trim();
                task = new Event(description, from, to);
                break;
            default:
                break;
            }
            taskList.getTasks().add(task);
            task.setDone(Objects.equals(status, "/"));
        }
        s.close();
        taskList.showList(ui);
    }

    /**
     * Writes tasks from tasks list to file for storage.
     *
     * @param filePath Path of file to write to.
     * @param taskList TaskList object to get tasks in String format to write to file.
     * @throws IOException If writing to file fails.
     */
    public void writeToFile(String filePath, TaskList taskList) throws IOException {
        FileWriter fw = new FileWriter(filePath);
        for (int i = 0; i < taskList.getTasks().size(); i++) {
            fw.write(taskList.getTasks().get(i).stringToFile());
            if (i != taskList.getTasks().size() - 1) {
                fw.write(System.lineSeparator());
            }
        }
        fw.close();
    }

    /**
     * Deletes unnecessary file/s before terminating program.
     *
     * @param filePath Path of file to be deleted.
     * @throws IOException If file deletion goes wrong.
     */
    public void deleteFile(String filePath) throws IOException {
        Path pathFile = Paths.get(filePath);
        System.out.println(OPENING + "Deleting " + filePath + "...");
        Files.delete(pathFile);
        System.out.println( filePath + " deleted." + CLOSING);
    }
}

