package persistence;

import model.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SomeLibraryTest extends JsonTestLibrary {
    @Test
    void testBookProperties() {
        // Create a Book with expected properties
        Book expectedBook = new Book("Book Title", "Author Name", "Genre", true);

        // Check if the Book properties match the expected values
        checkBookProperties("Book Title", "Author Name", "Genre", true, expectedBook);
    }
}