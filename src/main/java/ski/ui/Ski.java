package ski.ui;


import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.util.ArrayList;

import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Scanner;

import ski.parser.Parser;
import ski.storage.Storage;
import ski.task.Task;
import ski.task.TaskList;

public class Ski {
    private Ui ui;
    private Storage storage;
    private Parser parser;
    private TaskList taskList;
    public static final String TODO = "todo";
    public static final String DEADLINE = "deadline";
    public static final String EVENT = "event";
    public static final String DELETE = "delete";
    public static final String MARK = "mark";
    public static final String UNMARK = "unmark";
    public static final String FIND = "find";
    public static final String LIST = "list";
    public static final String BYE = "bye";
    
    public Ski() {
        ui = new Ui();
        storage = new Storage();
        parser = new Parser();
        ArrayList<Task> tasks = new ArrayList<>();
        taskList = new TaskList(tasks);
    }

    public void run() throws IOException {
        String input;
        Scanner in = new Scanner(System.in);

        ui.showGreetingsMessage();

        String listFile = "./data/list.txt";
        try {
            storage.createDirectoryIfNotExists(listFile);
        } catch (IOException e) {
            ui.showFailedToCreateDirectoriesMessage(listFile, e);
            return;
        }

        try {
            storage.createFileIfNotExists(listFile);
        } catch (FileAlreadyExistsException e) {
            ui.showFileAlreadyExistsMessage(listFile);
        } catch (IOException e) {
            ui.showFailedToCreateFileMessage(listFile, storage);
            return;
        }

        String tempFile = "./temp/temp.txt";
        try {
            storage.createDirectoryIfNotExists(tempFile);
        } catch (IOException e) {
            ui.showFailedToCreateDirectoriesMessage(tempFile, e);
            return;
        }

        try {
            storage.createFileIfNotExists(tempFile);
        } catch (FileAlreadyExistsException e) {
            ui.showFileAlreadyExistsMessage(tempFile);
        } catch (IOException e) {
            ui.showFailedToCreateFileMessage(tempFile, storage);
            return;
        }

        try {
            storage.copyFileToAnotherFile(listFile, tempFile);
        } catch (IOException e) {
            ui.showFailedToCopyFileToFileMessage(listFile, tempFile, e);
            return;
        }

        try {
            storage.printFileContents(tempFile, taskList, ui);
        } catch (FileNotFoundException e) {
            ui.showFileNotFoundMessage(tempFile);
            return;
        }

        boolean isByeRequest = false;
        while (!isByeRequest) {

            input = in.nextLine();

            String[] words = input.trim().split(" ",2);

            String request;
            try {
                request = parser.parseRequest(words);
            } catch (IllegalArgumentException e) {
                ui.showInvalidRequestMessage();
                continue;
            }

            Task task;
            try {
                task = parser.parseTask(request, words, taskList, ui);
            } catch (ArrayIndexOutOfBoundsException e) {
                ui.showMissingTaskOrDeadlineEventEntriesMessage();
                continue;
            }

            if ((request.equals(DELETE) || request.equals(MARK) || request.equals(UNMARK))
                    && task == null) {
                continue;
            }

            switch (request) {
            case TODO:
            case DEADLINE:
            case EVENT:
                taskList.addTask(task, ui);

                try {
                    storage.writeToFile(tempFile, taskList);
                } catch (IOException e) {
                    ui.showWriteToFileErrorMessage(tempFile, e);
                }
                break;

            case DELETE:
                taskList.deleteTask(task, ui);

                try {
                    storage.writeToFile(tempFile,taskList);
                } catch (IOException e) {
                    ui.showWriteToFileErrorMessage(tempFile, e);
                }
                break;

            case MARK:
            case UNMARK:
                taskList.changeTaskStatus(task, request.equals(MARK), ui);

                try {
                    storage.writeToFile(tempFile, taskList);
                } catch (IOException e) {
                    ui.showWriteToFileErrorMessage(tempFile, e);
                }
                break;

            case FIND:
                String keyword = task.getDescription();
                taskList.findTask(keyword, ui);
                break;


            case LIST:
                taskList.showList(ui);
                break;

            case BYE:
                storage.copyFileToAnotherFile(tempFile, listFile);

                try {
                    storage.deleteFile(tempFile);
                } catch (NoSuchFileException e) {
                    ui.showFileNotFoundMessage(tempFile);
                } catch (DirectoryNotEmptyException e) {
                    ui.showDirectoryNotEmptyMessage(tempFile, storage, e);
                } catch (IOException e) {
                    ui.showFailedToDeleteFileMessage(tempFile, e);
                } catch (SecurityException e) {
                    ui.showInsufficientPermissionForFileDeletionMessage(tempFile, e);
                }

                ui.showExitMessage();

                isByeRequest = true;

                break;

            default:
                ui.showUnableToReadRequestMessage();
                break;
            }
        }
    }

    public static void main(String[] args) throws IOException {
        new Ski().run();
    }
}
