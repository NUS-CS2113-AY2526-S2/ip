package Main;

import java.util.Scanner;

import Exception.AtlasException;
import Process.Storage;
import Process.Parse;
import Process.TaskList;

import Dialogue.ui;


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
               Parse.parseInput(input,tasklist);
               storage.saveData(tasklist);
               ui.printLinebreak();
            }

        sc.close();
    }
}
