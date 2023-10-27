
package persistence;

import model.Book;
import model.Library;
import model.Member;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class JsonWriterTest {
    private JsonWriter writer;
    private JsonReader reader;
    private Library testLibrary;

    @BeforeEach
    void runBefore() {
        writer = new JsonWriter("./data/testWriterLibrary.json");
        reader = new JsonReader("./data/testWriterLibrary.json");
        testLibrary = new Library(new ArrayList<>(), new ArrayList<>());  // Replace with actual book and member lists
    }

    @Test
    void testWriterGeneralLibrary() {
        try {

            // Add test data to the library
            Book book1 = new Book("Book 1", "Author 1", "Genre 1", true);
            Book book2 = new Book("Book 2", "Author 2", "Genre 2", true);
            testLibrary.addBook(book1);
            testLibrary.addBook(book2);

            Member member1 = new Member("Member 1", "123-456-7890", true);
            Member member2 = new Member("Member 2", "987-654-3210", true);
            testLibrary.addMember(member1);
            testLibrary.addMember(member2);

            // Write the library to a JSON file
            writer.open();
            writer.write(testLibrary);
            writer.close();

            // Read the library from the JSON file
            Library readLibrary = reader.read();

            // Verify that the read library matches the original testLibrary
            List<Book> books = readLibrary.getBooks();
            List<Member> members = readLibrary.getMembers();

            assertEquals(2, books.size());
            assertEquals(2, members.size());

            // You can add more specific assertions to check the properties of books and members
            // For example: assertEquals("Book 1", books.get(0).getTitle());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    // Add more test methods for different scenarios

    // For example, you can add a test method to handle an invalid file:

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }
}

//package persistence;
//
//import model.Book;
//import model.Library;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.io.File;
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.fail;
//
//public class JsonWriterTest {
//    private JsonWriter writer;
//    private JsonReader reader;
//    private Library testLibrary;
//    private static final String TEST_JSON_FILE = "./data/testWriterLibrary.json";
//
//    @BeforeEach
//    void runBefore() {
//        writer = new JsonWriter(TEST_JSON_FILE);
//        reader = new JsonReader(TEST_JSON_FILE);
//        testLibrary = new Library(new ArrayList<>(), new ArrayList<>());
//    }
//
//    @Test
//    void testWriterInvalidFile() {
//        try {
//            // Attempt to open a file with an invalid name
//            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
//            writer.open();
//            fail("IOException was expected");
//        } catch (IOException e) {
//            // Expected exception, test passes
//        }
//    }
//
//    @Test
//    void testWriterEmptyLibrary() {
//        try {
//            // Write an empty library to a JSON file
//            writer.open();
//            writer.write(testLibrary);
//            writer.close();
//
//            // Read the library from the JSON file
//            Library readLibrary = reader.read();
//
//            // Verify that the read library is empty
//            assertEquals(0, readLibrary.getBooks().size());
//            assertEquals(0, readLibrary.getMembers().size());
//        } catch (IOException e) {
//            fail("Exception should not have been thrown");
//        }
//    }
//
//    @Test
//    void testWriterGeneralLibrary() {
//        try {
//            // Add test data to the library
//            Book book1 = new Book("Book 1", "Author 1", "Genre 1", true);
//            Book book2 = new Book("Book 2", "Author 2", "Genre 2", true);
//            testLibrary.addBook(book1);
//            testLibrary.addBook(book2);
//
//            // Write the library to a JSON file
//            writer.open();
//            writer.write(testLibrary);
//            writer.close();
//
//            // Read the library from the JSON file
//            Library readLibrary = reader.read();
//
//            // Verify that the read library matches the original testLibrary
//            List<Book> books = readLibrary.getBooks();
//            assertEquals(2, books.size());
//
//            // You can add more specific assertions to check the properties of books
//            assertEquals("Book 1", books.get(0).getTitle());
//            assertEquals("Author 1", books.get(0).getAuthor());
//            assertEquals("Genre 1", books.get(0).getGenre());
//            assertEquals(true, books.get(0).getAvailable());
//
//            assertEquals("Book 2", books.get(1).getTitle());
//            assertEquals("Author 2", books.get(1).getAuthor());
//            assertEquals("Genre 2", books.get(1).getGenre());
//            assertEquals(true, books.get(1).getAvailable());
//        } catch (IOException e) {
//            fail("Exception should not have been thrown");
//        }
//    }
//}
//
