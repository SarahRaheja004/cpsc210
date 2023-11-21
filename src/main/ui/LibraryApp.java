package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class LibraryApp {
    private static final String JSON_STORE = "./data/library.json";
    private Library library;
    private Scanner scanner;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    public LibraryApp() throws FileNotFoundException {
        library = new Library(new ArrayList<>(), new ArrayList<>());
        scanner = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runLibrary();
    }

    private void runLibrary() {
        boolean keepGoing = true;
        String command;

        while (keepGoing) {
            displayMenu();
            command = scanner.nextLine();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("Goodbye!");
    }
    //EFFECTS: displays the menu for all the operations in the library management system

    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\tab -> add a book");
        System.out.println("\trb -> remove a book");
        System.out.println("\tam -> add a member");
        System.out.println("\trm -> remove a member");
        System.out.println("\tdb -> display available books");
        System.out.println("\tcb -> checkout a book for a member");
        System.out.println("\trt -> return a book from a member");
        System.out.println("\tq  -> quit");
        System.out.println("\tsf -> save library");
        System.out.println("\tlf -> load library");
    }

    //EFFECTS: gives a list of all commands for executing functions in the system
    private void processCommand(String command) {
        if ("ab".equals(command)) {
            addBook();
        } else if ("rb".equals(command)) {
            removeBook();
        } else if ("am".equals(command)) {
            addMember();
        } else if ("rm".equals(command)) {
            removeMember();
        } else if ("db".equals(command)) {
            displayAvailableBooks();
        } else if ("cb".equals(command)) {
            checkoutBookForMember();
        } else if ("rt".equals(command)) {
            returnBookFromMember();
        } else if ("sf".equals(command)) {
            saveLibrary();
        } else if ("lf".equals(command)) {
            loadLibrary();
        } else {
            System.out.println("Invalid selection");
        }
    }

    //MOFIFIES: this
    //EFFECTS: adds a given book to the library
    private void addBook() {
        System.out.println("Enter the title of the book:");
        String title = scanner.nextLine();
        System.out.println("Enter the author of the book:");
        String author = scanner.nextLine();
        System.out.println("Enter the genre of the book:");
        String genre = scanner.nextLine();
        library.addBook(new Book(title, author, genre, true));
        System.out.println("Book added successfully!");
    }

    //MODIFIES: this
    //EFFECTS: removes a given book from the library
    private void removeBook() {
        System.out.println("Enter the title of the book to be removed:");
        String title = scanner.nextLine();
        Book book = library.searchBook(title);
        if (book != null) {
            library.removeBook(book);
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found!");
        }
    }

    //MOFIFIES: this
    // EFFECTS: adds a given member to the library system
    private void addMember() {
        System.out.println("Enter the name of the member:");
        String name = scanner.nextLine();
        System.out.println("Enter the contact number of the member:");
        String contact = scanner.nextLine();
        library.addMember(new Member(name, contact, true));
        System.out.println("Member added successfully!");
    }

    // MOFIFIES: this
    //EFFECTS: removes a memeber from the library system
    private void removeMember() {
        System.out.println("Enter the name of the member to be removed:");
        String name = scanner.nextLine();
        // Assuming that you have a method to search a member by name in your Library class
        Member member = library.searchMember(name);
        if (member != null) {
            library.removeMember(member);
            System.out.println("Member removed successfully!");
        } else {
            System.out.println("Member not found!");
        }
    }

    private void displayAvailableBooks() {
        library.displayAvailableBooks();
    }

    //EFFECTS: checkouts the given book for a member if available and if member has a valid membership
    private void checkoutBookForMember() {
        System.out.println("Enter the name of the member:");
        String memberName = scanner.nextLine();
        System.out.println("Enter the title of the book:");
        String bookTitle = scanner.nextLine();
        Member member = library.searchMember(memberName);
        Book book = library.searchBook(bookTitle);
        if (member != null && book != null) {
            library.checkoutBook(member, book);
        } else {
            System.out.println("Member or Book not found!");
        }
    }

    private void returnBookFromMember() {
        System.out.println("Enter the name of the member:");
        String memberName = scanner.nextLine();
        System.out.println("Enter the title of the book:");
        String bookTitle = scanner.nextLine();
        Member member = library.searchMember(memberName);
        Book book = library.searchBook(bookTitle);
        if (member != null && book != null) {
            library.returnBook(member, book);
        } else {
            System.out.println("Member or Book not found!");
        }
    }


// referred to the application provided
    //EFFECTS: saves the current state of the library
    private void saveLibrary() {
        try {
            jsonWriter.open();
            jsonWriter.write(library);
            jsonWriter.close();
            System.out.println("Library saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }
//EFFECTS: gives the previous state of the library

    private void loadLibrary() {
        try {
            library = jsonReader.read();
            System.out.println("Library loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}