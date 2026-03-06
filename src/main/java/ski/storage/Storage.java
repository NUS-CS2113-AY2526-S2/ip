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
import java.util.Objects;
import java.util.Scanner;

import ski.task.Deadline;
import ski.task.Event;
import ski.task.Task;
import ski.task.TaskList;
import ski.task.ToDo;
import ski.ui.Ui;

public class Storage {
    private static final String LINE_DIVIDER = "-----------------------------------------------------------------------";
    private static final String OPENING = LINE_DIVIDER + System.lineSeparator();
    private static final String CLOSING = System.lineSeparator() + LINE_DIVIDER + System.lineSeparator();
    private static final String TODO = "T";
    private static final String DEADLINE = "D";
    private static final String EVENT = "E";

    public Storage() {
    }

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

    public Path getParentPath(String filePath) {
        Path pathList = Paths.get(filePath);
        return pathList.getParent();
    }

    public void createFileIfNotExists(String filePath) throws IOException {
        Path pathList = Paths.get(filePath);
            Files.createFile(pathList);
            System.out.println(filePath + " not found, created " + filePath + CLOSING);
    }

    public void copyFileToAnotherFile(String sourceFile, String destinationFile) throws IOException {
        Path pathSource = Paths.get(sourceFile);
        Path pathDestination = Paths.get(destinationFile);
        Files.copy(pathSource, pathDestination, REPLACE_EXISTING);
    }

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

    public void deleteFile(String filePath) throws IOException {
        Path pathFile = Paths.get(filePath);
        System.out.println(OPENING + "Deleting " + filePath + "...");
        Files.delete(pathFile);
        System.out.println( filePath + " deleted." + CLOSING);
    }
}

