package Main;

import java.util.Scanner;

import Exception.AtlasException;
import Process.Storage;
import Process.Parse;
import Process.TaskList;

import Dialogue.ui;

/**
 * Entry point of the Atlas application.
 * Initializes required components like main tasklist, loads stored tasks,
 * and handles the main command loop for user interaction.
 */


public class Atlas {

    public static void main(String[] args) throws AtlasException {
        Scanner sc = new Scanner(System.in);
        TaskList tasklist = new TaskList();
        Storage storage = new Storage();

        storage.loadData(tasklist);

        ui.printIntroduction();

        while(true){
               String input = sc.nextLine();
               if (input.equals("bye")){
                   ui.printExit();
                   break;
                }
               try {
                   Parse.parseInput(input, tasklist);
               } catch (AtlasException e) {
                   System.out.println(e.getMessage());
               }
               storage.saveData(tasklist);
               ui.printLinebreak();
            }

        sc.close();
    }
}
