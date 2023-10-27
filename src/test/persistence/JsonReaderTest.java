//package persistence;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//
//import model.Library;
//import model.Book;
//import model.Member;
//import persistence.JsonReader;
//import persistence.JsonTest;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class JsonReaderTest extends JsonTest{
//    private JsonReader reader;
//    private Member member1;
//    private Member member2;
//    private Library library;
//
//    @BeforeEach
//    void runBefore() {
//        member1 = new Member("Clary", "123-667-8898", true);
//        member2 = new Member("Emma", "445-887-9834", true);
//        library = new Library(new ArrayList<>(), new ArrayList<>());
//    }
//
//    @Test
//    void testReaderNonExistentFile() {
//        reader = new JsonReader("./data/noSuchFile.json");
//        try {
//            Library library = reader.read();
//            fail("IOException expected");
//        } catch (IOException e) {
//            // Pass
//        }
//    }
//
//    @Test
//    void testReaderEmptyLibrary() {
//        reader = new JsonReader("./data/testReaderEmptyLibrary.json");
//        try {
//            Library library = reader.read();
//            assertEquals(0, library.getBooks().size());
//            assertEquals(0, library.getMembers().size());
//        } catch (IOException e) {
//            fail("Couldn't read from file");
//        }
//    }
//
//    @Test
//    void testReaderGeneralLibrary() {
//        reader = new JsonReader("./data/testReaderGeneralLibrary.json");
//        try {
//            Library library = reader.read();
//            List<Book> books = library.getBooks();
//            List<Member> members = library.getMembers();
//
//            // Verify the properties of books and members as needed
//            assertEquals(2, books.size());
//            assertEquals(2, members.size());
//
//            // Example assertions for specific properties
//            assertEquals("Think and get Rich", books.get(0).getTitle());
//            assertEquals("Great Expectations", books.get(1).getTitle());
//            assertEquals("Member 1", members.get(0).getName());
//            assertEquals("Member 2", members.get(1).getName());
//
//        } catch (IOException e) {
//            fail("Couldn't read from file");
//        }
//    }
//}
//

package persistence;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import model.Member;
import model.Book;
import model.Library;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.json.*;
import static org.junit.jupiter.api.Assertions.fail;

public class JsonReaderTest {
    //private JsonReader reader;

    //@BeforeEach
    //void runBefore() {
        //reader = new JsonReader("./data/testLibrary.json");
        //}

        @Test
        void testReaderNonExistentFile() {
            JsonReader reader = new JsonReader("./data/noSuchFile.json");
            try {
                Library library = reader.read();
                fail("IOException expected");
            } catch (IOException e) {
                // Pass
            }
        }

        @Test
        void testReaderEmptyLibrary() {
            JsonReader reader = new JsonReader("./data/testReaderEmptyLibrary.json");
            try {
                Library library = reader.read();
                assertEquals(0, library.getBooks().size());
                assertEquals(0, library.getMembers().size());
            } catch (IOException e) {
                fail("Couldn't read from file");
            }
        }

        @Test
        void testReaderGeneralLibrary() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralLibrary.json");
            try {
                Library library = reader.read();
                List<Book> books = library.getBooks();
                List<Member> members = library.getMembers();

                assertEquals(2, books.size());
                assertEquals(2, members.size());

                // Verify the properties of books and members as needed
            } catch (IOException e) {
                fail("Couldn't read from file");
            }
        }
    }

