package ui;

import java.io.FileNotFoundException;

//referred to the sample application provided
public class Main {
    public static void main(String[] args) {
        try {
            new LibraryApp();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run the library application: file not found");
        }
    }
}


