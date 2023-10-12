package ui;


import model.Library;

import java.util.Scanner;

public class LibraryApp {
    Scanner scanner = new Scanner(System.in);

    public LibraryApp() {
        // constructor
    }

    public void userInputs() {
        System.out.println("Do you want to continue? ");
        String answer = scanner.nextLine();
        if (answer == "y" || answer == "Y") {
            System.out.println("Welcome! How can I help you? ");
        }
    }


}
