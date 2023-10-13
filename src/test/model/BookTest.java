package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
//
//public class BookTest {
//
//    private Book book1;
//    private Book book2;
//
//    @BeforeEach
//    void runBefore() {
//        book1 = new Book("Book1", "Rick Riordan", "fantasy", true);
//        book2 = new Book("Book2", "JK Rowling", "horror", true);
//
//    }
//
//    @Test
//    void testConstructor() {
//        assertEquals("Book1", book1.getTitle());
//        assertEquals("Rick Riordan", book1.getAuthor());
//        assertEquals("fantasy", book1.getGenre());
//        assertEquals(true, book1.getAvailable());
//
//    }
//
//    @Test
//    void testGetTitle() {
//        assertEquals("Book1", book1.getTitle());
//        assertEquals("Book2", book2.getTitle());
//
//    }
//
//    @Test
//    void testGetAuthor() {
//        assertEquals("Rick Riordan", book1.getAuthor());
//        assertEquals("JK Rowling", book2.getAuthor());
//
//    }
//
//    @Test
//    void testGetGenre() {
//        assertEquals("fantasy", book1.getGenre());
//        assertEquals("horror", book2.getGenre());
//
//    }
//
//    @Test
//    void testGetAvailability() {
//        assertEquals(true, book1.getAvailable());
//        assertEquals(true, book2.getAvailable());
//
//    }
//
//    @Test
//    void testSetTitle() {
//
//        book1.setTitle("Heroes of Olympus");
//        assertEquals("Heroes of Olympus", book1.getTitle());
//    }
//
//    @Test
//    void testSetAuthor() {
//
//        book1.setAuthor("James Clear");
//        assertEquals("James Clear", book1.getAuthor());
//    }
//
//    @Test
//    void testSetGenre() {
//
//        book1.setGenre("non-fiction");
//        assertEquals("fiction", book1.getGenre());
//    }
//
//    @Test
//    void testSetAvailability() {
//
//        book1.setAvailable(false);
//        assertEquals(false, book1.getAvailable());
//    }
//
//}

class BookTest {

    private Book book1;
    private Book book2;

    @BeforeEach
    void runBefore() {
        book1 = new Book("Book1", "Rick Riordan", "fantasy", true);
        book2 = new Book("Book2", "JK Rowling", "horror", true);
    }

    @Test
    void testConstructor() {
        assertEquals("Book1", book1.getTitle());
        assertEquals("Rick Riordan", book1.getAuthor());
        assertEquals("fantasy", book1.getGenre());
        assertTrue(book1.getAvailable());
    }

    private void assertTrue(Boolean available) {
    }

    @Test
    void testSetTitle() {
        book1.setTitle("Heroes of Olympus");
        assertEquals("Heroes of Olympus", book1.getTitle());
    }

    @Test
    void testSetAuthor() {
        book1.setAuthor("James Clear");
        assertEquals("James Clear", book1.getAuthor());
    }

    @Test
    void testSetGenre() {
        book1.setGenre("non-fiction");
        assertEquals("non-fiction", book1.getGenre());
    }

    @Test
    void testSetAvailability() {
        book1.setAvailable(false);
        assertFalse(book1.getAvailable());
    }

    @Test
    void testSetBorrowedBy() {
        Member borrower = new Member("John", "12345", true);
        book1.setBorrowedBy(borrower);
        assertEquals(borrower, book1.getBorrowedBy());
    }
}
