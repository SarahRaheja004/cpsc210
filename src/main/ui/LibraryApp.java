package ui;


import model.Book;
import model.Library;

import java.lang.reflect.Member;
import java.util.Scanner;


public class LibraryApp {
    private Scanner scanner;

    // constructor
    public LibraryApp() {
        scanner = new Scanner(System.in);
        userInputs();

    }

    public void userInputs() {

        String input;

        while (true) {
            System.out.println("Do you want to access the library system? ");
            input = scanner.next();

            if (input == "n" || input == "N") {
                break;
            }

            System.out.println("What is the Title of the book? ");
            String name = scanner.nextLine();
            scanner.nextLine();

            System.out.println("What is the Name of the author? ");
            String author = scanner.nextLine();
            scanner.nextLine();

            System.out.println("What is the genre of the book? ");
            String genre = scanner.nextLine();
            scanner.nextLine();

            System.out.println("What is the availability of the book? ");
            Boolean availability = scanner.nextBoolean();
            scanner.nextLine();

            Book book = new Book(name, author, genre, availability);

        }
    }
}