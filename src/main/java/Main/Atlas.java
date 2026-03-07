package Main;

import java.util.Scanner;
import java.util.*;
import java.io.*;

import Exception.AtlasException;
import Process.Storage;
import Process.Parse;
import Process.TaskList;

import Dialogue.Response;


public class Atlas {

    public static void main(String[] args) throws AtlasException {
        Scanner sc = new Scanner(System.in);
        TaskList tasklist = new TaskList();
        Storage storage = new Storage();

        storage.loadData(tasklist);

        Response.printIntroduction();

        while(true){
               String input = sc.nextLine();
               if (input.equals("bye")){
                   Response.printExit();
                   break;
                }
               Parse.parseInput(input,tasklist);
               storage.saveData(tasklist);
               Response.printLinebreak();
            }

        sc.close();
    }
}
