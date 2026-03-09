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

/**
 * A command-line application that manages tasks for users.
 * This is the entry point of the application.
 */
public class Ski {
    private Ui ui;
    private Storage storage;
    private Parser parser;
    private TaskList taskList;
    private static final String YES = "yes";
    private static final String NO = "no";
    public static final String TODO = "todo";
    public static final String DEADLINE = "deadline";
    public static final String EVENT = "event";
    public static final String DELETE = "delete";
    public static final String MARK = "mark";
    public static final String UNMARK = "unmark";
    public static final String FIND = "find";
    public static final String LIST = "list";
    public static final String BYE = "bye";

    /**
     * Constructor that initializes a new instance of the Ski class with
     * Ui, Storage, Parser and TaskList objects.
     */
    public Ski() {
        ui = new Ui();
        storage = new Storage();
        parser = new Parser();
        ArrayList<Task> tasks = new ArrayList<>();
        taskList = new TaskList(tasks);
    }

    /**
     * Executes file operations of creating a main and temporary text file and their parent directories
     * if non-existent, copying contents of the main file to the temporary file, then printing the contents from
     * the temporary file. Then reads user input and executes user requests until user inputs 'bye' request
     * which terminates program.
     *
     * @throws IOException If file operations fail.
     */
    public void run() throws IOException {
        ui.showGreetingsMessage();

        String listFile = "./data/list.txt";
        String tempFile = "./temp/temp.txt";

        boolean isDataDirectoryExist = storage.checkIfDirectoryExists(listFile);
        boolean isTempDirectoryExist = storage.checkIfDirectoryExists(tempFile);
        boolean isListFileExist = storage.checkIfFileExists(listFile);

        boolean isAnyDirectoryOrFileNotFound = !isDataDirectoryExist || !isTempDirectoryExist || !isListFileExist;

        boolean isOptionSelected = false;
        boolean isNoSelected = false;

        if (isAnyDirectoryOrFileNotFound) {

            ui.showRequiredDirectoriesAndFilesDoNotExistMessage(isDataDirectoryExist, isTempDirectoryExist,
                    isListFileExist, listFile, tempFile, storage);

            while (!isOptionSelected) {
                String choice;
                Scanner in = new Scanner(System.in);
                choice = in.nextLine();

                switch (choice) {
                case YES:

                    ui.showYesOptionSelectedMessage(listFile, tempFile, storage);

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

                    isOptionSelected = true;
                    break;

                case NO:

                    ui.showNoOptionSelectedMessage();
                    isNoSelected = true;
                    isOptionSelected = true;
                    break;

                default:
                    ui.showSelectOptionMessage();
                    break;
                }
            }
        }

        if (isNoSelected) {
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

        String input;
        Scanner in = new Scanner(System.in);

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
                ui.showMissingTaskOrKeywordOrDeadlineEventEntriesMessage();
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

    /**
     * Entry point of program.
     *
     * @param args Arguments for command-line input, not used.
     * @throws IOException If file operations fail.
     */
    public static void main(String[] args) throws IOException {
        new Ski().run();
    }
}
