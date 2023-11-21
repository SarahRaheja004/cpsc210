package ui;

import model.Book;
import model.Library;
import model.Member;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class LibraryGUI extends JFrame {
    private Library library;
    private List<Book> books;
    private List<Member> members;

    private JButton addBookButton;
    private JButton displayBooksButton;
    private JButton addMemberButton;
    private JButton displayMembersButton;


    @SuppressWarnings({"checkstyle:MethodLength", "checkstyle:SuppressWarnings"})
    public LibraryGUI() {
        library = new Library(new ArrayList<>(), new ArrayList<>());
        books = library.getBooks();
        members = library.getMembers();

        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        addBookButton = new JButton("Add Book");
        addBookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Prompt for book details
                String title = JOptionPane.showInputDialog("Enter the book title:");
                String author = JOptionPane.showInputDialog("Enter the book author:");
                String genre = JOptionPane.showInputDialog("Enter the book genre:");

                // Create a new book with user-provided details
                Book newBook = new Book(title, author, genre, true);
                library.addBook(newBook);
                JOptionPane.showMessageDialog(null, "Book added successfully!");
            }
        });

        displayBooksButton = new JButton("Display Available Books");
        displayBooksButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Example: Displaying available books
                displayAvailableBooks();
            }
        });

        addMemberButton = new JButton("Add Member");
        addMemberButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Prompt for member details
                String name = JOptionPane.showInputDialog("Enter the member name:");
                String contact = JOptionPane.showInputDialog("Enter the member contact number:");

                // Create a new member with user-provided details
                Member newMember = new Member(name, contact, true);
                library.addMember(newMember);
                JOptionPane.showMessageDialog(null, "Member added successfully!");
            }
        });

        displayMembersButton = new JButton("Display Members");
        displayMembersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Example: Displaying members
                displayMembers();
            }
        });

        add(addBookButton);
        add(displayBooksButton);
        add(addMemberButton);
        add(displayMembersButton);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
    }

    private void displayAvailableBooks() {
        StringBuilder message = new StringBuilder("Available Books:\n");
        for (Book book : books) {
            if (book.getAvailable()) {
                message.append(book.getTitle()).append(", ").append(book.getAuthor()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(null, message.toString());
    }

    private void displayMembers() {
        StringBuilder message = new StringBuilder("Members:\n");
        for (Member member : members) {
            message.append(member.getName()).append(", ").append(member.getNumber()).append("\n");
        }
        JOptionPane.showMessageDialog(null, message.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LibraryGUI();
            }
        });
    }
}


//package ui;
//
//import model.Book;
//import model.Library;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.util.ArrayList;
//import java.util.List;
//
//public class LibraryGUI extends JFrame {
//    private Library library;
//    private List<Book> books;
//
//    private JButton addBookButton;
//    private JButton displayBooksButton;
//
//    public LibraryGUI() {
//        library = new Library(new ArrayList<>(), new ArrayList<>());
//        books = library.getBooks();
//
//        setTitle("Library Management System");
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setLayout(new FlowLayout());
//
//        addBookButton = new JButton("Add Book");
//        addBookButton.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                // Prompt for book details
//                String title = JOptionPane.showInputDialog("Enter the book title:");
//                String author = JOptionPane.showInputDialog("Enter the book author:");
//                String genre = JOptionPane.showInputDialog("Enter the book genre:");
//
//                // Create a new book with user-provided details
//                Book newBook = new Book(title, author, genre, true);
//                library.addBook(newBook);
//                JOptionPane.showMessageDialog(null, "Book added successfully!");
//            }
//        });
//
//        displayBooksButton = new JButton("Display Available Books");
//        displayBooksButton.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                // Example: Displaying available books
//                displayAvailableBooks();
//            }
//        });
//
//        add(addBookButton);
//        add(displayBooksButton);
//
//        pack();
//        setLocationRelativeTo(null);
//        setVisible(true);
//        setResizable(false);
//    }
//
//    private void displayAvailableBooks() {
//        StringBuilder message = new StringBuilder("Available Books:\n");
//        for (Book book : books) {
//            if (book.getAvailable()) {
//                message.append(book.getTitle()).append(", ").append(book.getAuthor()).append("\n");
//            }
//        }
//        JOptionPane.showMessageDialog(null, message.toString());
//    }
//
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(new Runnable() {
//            @Override
//            public void run() {
//                new LibraryGUI();
//            }
//        });
//    }
//}

