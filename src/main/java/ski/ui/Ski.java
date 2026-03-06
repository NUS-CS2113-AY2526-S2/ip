package ski.ui;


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
    private static ArrayList<Task> tasks = new ArrayList<>();
    
    public Ski() {
        ui = new Ui();
        storage = new Storage();
        parser = new Parser();
        taskList = new TaskList();
    }

    public void run() throws IOException {
        String input;
        Scanner in = new Scanner(System.in);

        ui.showGreetingsMessage();

        String listFile = "./data/list.txt";
        storage.createDirectoryIfNotExists(listFile);
        storage.createFileIfNotExists(listFile);

        String tempFile = "./temp/temp.txt";
        storage.createDirectoryIfNotExists(tempFile);
        storage.createFileIfNotExists(tempFile);

        storage.copyFileToAnotherFile(listFile, tempFile);

        try {
            storage.printFileContents(tempFile, tasks, taskList, ui);
        } catch (FileNotFoundException e) {
            ui.showFileNotFoundMessage();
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
                task = parser.parseTask(request, words, tasks, ui);
            } catch (ArrayIndexOutOfBoundsException e) {
                ui.showMissingTaskOrDeadlineOrEventEntriesMessage();
                continue;
            }

            if ((request.equals("delete") || request.equals("mark") || request.equals("unmark"))
                    && task == null) {
                continue;
            }

            switch (request) {
            case "todo":
            case "deadline":
            case "event":
                taskList.addTask(tasks, task, ui);

                try {
                    storage.writeToFile(tempFile, tasks);
                } catch (IOException e) {
                    ui.showWriteToFileErrorMessage(e);
                }
                break;
            case "delete":
                taskList.deleteTask(tasks, task, ui);

                try {
                    storage.writeToFile(tempFile,tasks);
                } catch (IOException e) {
                    ui.showWriteToFileErrorMessage(e);
                }
                break;
            case "mark":
            case "unmark":
                taskList.changeTaskStatus(tasks, task, request.equals("mark"), ui);

                try {
                    storage.writeToFile(tempFile, tasks);
                } catch (IOException e) {
                    ui.showWriteToFileErrorMessage(e);
                }
                break;
            case "list":
                taskList.showList(tasks, ui);
                break;
            case "bye":

                storage.copyFileToAnotherFile(tempFile, listFile);

                storage.deleteFile(tempFile);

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
