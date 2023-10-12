package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


class LibraryTest {

    private Library libraryTest;
    private List<Book> books;
    private List<Member> members;
    private Book testBookOne;
    private Book testBookTwo;

    @BeforeEach
    void runBefore() {
        libraryTest = new Library(null, null);
        testBookOne = new Book("Harry Potter", "JK Rowling", "fantasy", true);
        testBookTwo = new Book("Percy Jackson", "Rick Riordan", "action", true);
    }

    @Test
    void testConstructor() {
        assertEquals(0, books.size());
        assertEquals(0, members.size());
    }

    @Test
    void testLookOneBook() {
        books.add(testBookOne);
        assertEquals(1, books.size());
        assertEquals(0, members.size());
        assertEquals(testBookOne, libraryTest.searchBook("Harry Potter"));
    }

    @Test
    void testLookMoreThanOneBook() {
        books.add(testBookOne);
        books.add(testBookTwo);
        assertEquals(2, books.size());
        assertEquals(0, members.size());
        assertEquals(testBookOne, libraryTest.searchBook("Harry Potter"));
        assertEquals(testBookTwo, libraryTest.searchBook("Percy Jackson"));

    }

    @Test
    void testDisplayAvailableBooksOneBook() {
        books.add(testBookOne);
        assertEquals(1, books.size());
        assertEquals(0, members.size());
        assertEquals(testBookOne, books.get(0));

    }
    








}