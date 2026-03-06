package ski.storage;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

import ski.task.Deadline;
import ski.task.Event;
import ski.task.Task;
import ski.task.TaskList;
import ski.task.ToDo;
import ski.ui.Ui;

public class Storage {
    private static final String LINE_DIVIDER = "--------------------------------------------------------------";
    private static final String OPENING = LINE_DIVIDER + System.lineSeparator();
    private static final String CLOSING = System.lineSeparator() + LINE_DIVIDER + System.lineSeparator();

    public Storage() {
    }

    public void createDirectoryIfNotExists(String filePath) throws IOException {
        Path parentDir = getParentPath(filePath);
        try {
            if (parentDir != null) {
                boolean parentDirExists = Files.exists(parentDir);
                if (!parentDirExists) {
                    Files.createDirectories(parentDir);
                    System.out.println(parentDir +  " does not exist, creating " + parentDir + CLOSING);
                }
            } else {
                System.out.println(OPENING + "Path does not have a parent." + CLOSING);
            }
        } catch (IOException e) {
            System.out.println(OPENING
                    + "Failed to create directory/ies for " + filePath + e.getMessage()
                    + CLOSING);
        }
    }

    private Path getParentPath(String filePath) {
        Path pathList = Paths.get(filePath);
        return pathList.getParent();
    }

    public void createFileIfNotExists(String filePath) throws IOException {
        Path pathList = Paths.get(filePath);
        try {
            Files.createFile(pathList);
            System.out.println(filePath + " did not exist. Created " + filePath + CLOSING);
        } catch (FileAlreadyExistsException e) {
            System.out.println(filePath + " already exists.");
        } catch (IOException e) {
            System.out.println(getParentPath(filePath) + " does not exist.");
        }
    }

    public void copyFileToAnotherFile(String sourceFile, String destinationFile) {
        Path pathSource = Paths.get(sourceFile);
        Path pathDestination = Paths.get(destinationFile);
        try {
            Files.copy(pathSource, pathDestination, REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println(OPENING
                    + "Copying " + sourceFile + " to " + destinationFile + " went wrong: " + e.getMessage()
                    + CLOSING);
        }
    }

    public void printFileContents(String filePath, ArrayList<Task> tasks, TaskList taskList, Ui ui) throws FileNotFoundException {
        File f = new File(filePath);
        Scanner s = new Scanner(f);
        while (s.hasNext()) {
            String[] details = s.nextLine().split("\\|");
            String type = details[0].trim();
            String status = details[1].trim();
            String description = details[2].trim();
            Task task = new Task(description);
            switch (type) {
            case "T":
                task = new ToDo(description);
                break;
            case "D":
                String by = details[3].trim();
                task = new Deadline(description, by);
                break;
            case "E":
                String from = details[3].trim();
                String to = details[4].trim();
                task = new Event(description, from, to);
                break;
            default:
                break;
            }
            tasks.add(task);
            task.setDone(Objects.equals(status, "/"));
        }
        s.close();
        taskList.showList(tasks, ui);
    }

    public void writeToFile(String filePath, ArrayList<Task> tasks) throws IOException {
        FileWriter fw = new FileWriter(filePath);
        for (int i = 0; i < tasks.size(); i++) {
            fw.write(tasks.get(i).stringToFile());
            if (i != tasks.size() - 1) {
                fw.write(System.lineSeparator());
            }
        }
        fw.close();
    }

    public void deleteFile(String filePath) {
        Path pathFile = Paths.get(filePath);
        try {
            System.out.println(OPENING + "Deleting " + filePath + "...");
            Files.delete(pathFile);
            System.out.println( filePath + " deleted." + CLOSING);
        } catch (NoSuchFileException e) {
            System.out.println(OPENING + filePath + " not found: " + e.getMessage() + CLOSING);
        } catch (DirectoryNotEmptyException e) {
            System.out.println(OPENING + "Directory not empty: " + e.getMessage() + CLOSING);
        } catch (IOException e) {
            System.out.println(OPENING + "Something went wrong: " + e.getMessage() + CLOSING);
        } catch (SecurityException e) {
            System.out.println(OPENING + "Insufficient permission to delete " + filePath + e.getMessage()
                    + CLOSING);
        }
    }
}

