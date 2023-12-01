package ui;

import model.Book;
import model.EventLog;
import model.Event;
import model.Library;
import model.Member;
import persistence.JsonReader;
import persistence.JsonWriter;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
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
    private JButton saveDataButton;
    private JButton loadDataButton;
    private JButton showImageButton;
    private JButton removeBookButton;
    private JButton removeMemberButton;
    //private JButton viewLogsButton;
    private static JsonWriter jsonWriter;
    private static JsonReader jsonReader;

    public LibraryGUI() {
        initialize();
        setupButtons();
        configureWindow();


    }

    // EFFECTS: Initializes the Library object, lists of books and members, and JSON reader/writer.
    private void initialize() {
        displaySplashScreen();
        library = new Library(new ArrayList<>(), new ArrayList<>());
        books = library.getBooks();
        members = library.getMembers();
        jsonReader = new JsonReader("./data/library.json");
        jsonWriter = new JsonWriter("./data/library.json");
    }



    // EFFECTS:  Sets up various buttons with specified text, color, and associated actions.
    private void setupButtons() {
        addBookButton = createButton("Add Book", Color.GREEN, this::bookDetails);
        displayBooksButton = createButton("Display Available Books", Color.GREEN, this::displayBooks);
        addMemberButton = createButton("Add Member", Color.BLUE, this::getMember);
        displayMembersButton = createButton("Display Members", Color.BLUE, this::displayMembers);
        saveDataButton = createButton("Save Data", Color.YELLOW, this::saveData);
        loadDataButton = createButton("Load Data", Color.YELLOW, this::loadData);
        showImageButton = createButton("Show Image", null, this::showImage);
        removeBookButton = createButton("Remove Book", Color.RED, this::removeBook);
        removeMemberButton = createButton("Remove Member", Color.RED, this::removeMember);
        //viewLogsButton = createButton("View Logs", Color.GRAY, this::viewLogs);

        add(addBookButton);
        add(displayBooksButton);
        add(addMemberButton);
        add(displayMembersButton);
        add(saveDataButton);
        add(loadDataButton);
        add(showImageButton);
        add(removeBookButton);
        add(removeMemberButton);
        //add(viewLogsButton);
    }

    // EFFECTS: creates a new JButton with the given text,color and action
    private JButton createButton(String text, Color color, Runnable action) {
        JButton button = new JButton(text);
        if (color != null) {
            button.setBackground(color);
        }
        button.addActionListener(e -> action.run());
        return button;
    }



    private void configureWindow() {
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new FlowLayout());
        windowAdapter();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
    }



    // EFFECTS: displays the image on the button click
    private void showImage() {
        showImageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displaySplashScreen();

            }
        });
    }

    // EFFECTS: displays the members on the button click
    private void displayMember() {
        displayMembersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Example: Displaying members
                displayMembers();
            }
        });
    }

    // EFFECTS: displays the list of books on the button click
    private void displayBooks() {
        displayBooksButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Example: Displaying available books
                displayAvailableBooks();
            }
        });
    }

    //  EFFECTS: Loads library data from file on button click.
    private void loadData() {
        loadDataButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadLibraryData();
            }
        });
    }


    // MODIFIES : library
    // EFFECTS: saves the added data to the file
    private void saveData() {
        saveDataButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveLibraryData();
            }
        });
    }

    // MODIFIES: library, books
    // EFFECTS: adds the given book to book list by prompting for details
    private void bookDetails() {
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
    }

    // MODIFIES: library, members
    // EFFECTS: adds the given member to list of members
    private void getMember() {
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
    }

    //EFFECTS: Handles the window closing event, prompting for data save.
    private void windowAdapter() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int option = JOptionPane.showConfirmDialog(
                        LibraryGUI.this,
                        "Do you want to save library data before closing?",
                        "Save Data",
                        JOptionPane.YES_NO_OPTION);

                if (option == JOptionPane.YES_OPTION) {
                    saveLibraryData();
                }
                System.exit(0);  // Close the application after handling the event
            }
        });
    }

    //EFFECTS: Shows a splash screen with an image for a short duration.
    private void displaySplashScreen() {
        ImageIcon splashIcon = new ImageIcon("C:\\Users\\prave\\Downloads\\Image.png");

        JLabel splashLabel = new JLabel(splashIcon);

        JFrame splashFrame = new JFrame("Library Management System");
        splashFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        splashFrame.add(splashLabel);
        splashFrame.pack();
        splashFrame.setLocationRelativeTo(null);
        splashFrame.setVisible(true);

        Timer timer = new Timer(3000, e -> splashFrame.dispose());
        timer.setRepeats(false);
        timer.start();
    }


    //EFFECTS: displays the books added to the library
    private void displayAvailableBooks() {
        StringBuilder message = new StringBuilder("Available Books:\n");
        for (Book book : books) {
            if (book.getAvailable()) {
                message.append(book.getTitle()).append(", ").append(book.getAuthor()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(null, message.toString());
    }

    //EFFECTS: displays the list of members in the library
    private void displayMembers() {
        StringBuilder message = new StringBuilder("Members:\n");
        for (Member member : members) {
            message.append(member.getName()).append(", ").append(member.getNumber()).append("\n");
        }
        JOptionPane.showMessageDialog(null, message.toString());
    }

    // MODIFIES: books, library
    // EFFECTS: removes the book from the given list of books
    private void removeBook() {
        String title = JOptionPane.showInputDialog("Enter the title of the book to remove:");
        Book bookToRemove = library.searchBook(title);

        if (bookToRemove != null) {
            library.removeBook(bookToRemove);
            JOptionPane.showMessageDialog(null, "Book removed successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: members, library
    // EFFECTS: removes the member from the list of members
    private void removeMember() {
        String name = JOptionPane.showInputDialog("Enter the name of the member to remove:");
        Member memberToRemove = library.searchMember(name);

        if (memberToRemove != null) {
            library.removeMember(memberToRemove);
            JOptionPane.showMessageDialog(null, "Member removed successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    //EFFECTS: Saves library data to file during window closing.
    private void saveLibraryData() {
        try {
            jsonWriter.open();
            jsonWriter.write(library);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Library data saved successfully!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving library data: File not found", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving library data: "
                            +
                            e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // EFFECTS:  Saves library data from file during window closing.
    private void loadLibraryData() {
        try {
            library = jsonReader.read();
            books = library.getBooks();
            members = library.getMembers();
            JOptionPane.showMessageDialog(this, "Library data loaded successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error loading library data: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }





    // EFFECTS: Handles the window closing event, prompting for data save.
    @Override
    protected void processWindowEvent(WindowEvent e) {
        if (e.getID() == WindowEvent.WINDOW_CLOSING) {
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to save library data before closing?",
                    "Save Data",
                    JOptionPane.YES_NO_OPTION);

            if (option == JOptionPane.YES_OPTION) {
                saveLibraryData();
            }
            System.exit(0);  // Close the application after handling the event
        }
        super.processWindowEvent(e);
    }




    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                new LibraryGUI();
                Runtime.getRuntime().addShutdownHook(new Thread(() -> printLoggedEvents()));
            }
        });


    }


    private static void printLoggedEvents() {
        EventLog eventLog = EventLog.getInstance();
        StringBuilder logMessage = new StringBuilder("Logged Events\n");
        for (Event event : eventLog) {
            logMessage.append(event.getDate()).append(": ").append(event.getDescription()).append("\n");
        }
        System.out.println(logMessage.toString());
    }











}



