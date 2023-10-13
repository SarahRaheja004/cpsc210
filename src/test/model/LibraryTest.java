package model;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

//
//class LibraryTest {
//
//    private Library libraryTest;
//    private List<Book> books;
//    private List<Member> members;
//    private Book testBookOne;
//    private Book testBookTwo;
//    private Member testMember1;
//    private Member testMember2;
//
//    @BeforeEach
//    void runBefore() {
//        libraryTest = new Library(null, null);
//        testBookOne = new Book("Harry Potter", "JK Rowling", "fantasy", true);
//        testBookTwo = new Book("Percy Jackson", "Rick Riordan", "action", true);
//        testMember1 = new Member("Member1", "45454545", true);
//        testMember2 = new Member("Member2", "23232323", true);
//
//    }
//
//    @Test
//    void testConstructor() {
//        assertEquals(0, books.size());
//        assertEquals(0, members.size());
//    }
//
//    @Test
//    void testLookOneBook() {
//        books.add(testBookOne);
//        assertEquals(1, books.size());
//        assertEquals(0, members.size());
//        assertEquals(testBookOne, libraryTest.searchBook("Harry Potter"));
//    }
//
//    @Test
//    void testLookMoreThanOneBook() {
//        books.add(testBookOne);
//        books.add(testBookTwo);
//        assertEquals(2, books.size());
//        assertEquals(0, members.size());
//        assertEquals(testBookOne, libraryTest.searchBook("Harry Potter"));
//        assertEquals(testBookTwo, libraryTest.searchBook("Percy Jackson"));
//
//    }
//
//    @Test
//    void testDisplayAvailableBooksOneBook() {
//        books.add(testBookOne);
//        assertEquals(1, books.size());
//        assertEquals(0, members.size());
//        assertEquals(testBookOne, books.get(0));
//
//    }
//
//    @Test
//    void testRemoveOneBook() {
//        books.add(testBookOne);
//        books.add(testBookTwo);
//        libraryTest.removeBook(testBookOne);
//        assertEquals(1, books.size());
//        assertEquals(0, members.size());
//        assertEquals(testBookTwo, books.get(0));
//
//    }
//
//    @Test
//    void testRemoveMultipleBook() {
//        books.add(testBookOne);
//        books.add(testBookTwo);
//        libraryTest.removeBook(testBookOne);
//        libraryTest.removeBook(testBookTwo);
//        assertEquals(0, books.size());
//        assertEquals(0, members.size());
//    }
//
//    //@Test
//    //void testAddOneMember() {
//        //libraryTest.addMember(testMember1);
//        //assertEquals(1, members.size());
//        //assertEquals(0, books.size());
//        //assertEquals(testMember1, members.get(0));
//        //assertEquals(testMember1, libraryTest.addMember(testMember1));
//
//
//    }
//


class LibraryTest {

    private Library libraryTest;
    private List<Book> books;
    private List<Member> members;

    @BeforeEach
    void runBefore() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        libraryTest = new Library(books, members);
    }

    @Test
    void testConstructor() {
        assertEquals(0, books.size());
        assertEquals(0, members.size());
    }

    @Test
    void testAddOneBook() {
        Book testBook = new Book("Harry Potter", "JK Rowling", "fantasy", true);
        libraryTest.addBook(testBook);

        assertEquals(1, books.size());
        assertEquals(testBook, libraryTest.searchBook("Harry Potter"));
    }

    @Test
    void testAddMultipleBooks() {
        Book testBook1 = new Book("Harry Potter", "JK Rowling", "fantasy", true);
        Book testBook2 = new Book("Percy Jackson", "Rick Riordan", "action", true);
        libraryTest.addBook(testBook1);
        libraryTest.addBook(testBook2);

        assertEquals(2, books.size());
        assertEquals(testBook1, libraryTest.searchBook("Harry Potter"));
        assertEquals(testBook2, libraryTest.searchBook("Percy Jackson"));
    }

    @Test
    void testDisplayAvailableBooks() {
        Book testBook1 = new Book("Harry Potter", "JK Rowling", "fantasy", true);
        Book testBook2 = new Book("Percy Jackson", "Rick Riordan", "action", false);
        libraryTest.addBook(testBook1);
        libraryTest.addBook(testBook2);

        // Redirect console output to check if the correct books are displayed
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        libraryTest.displayAvailableBooks();

        String expectedOutput = "Available Books:\nHarry Potter,JK Rowling\n";
        assertEquals(expectedOutput, outContent.toString());
    }
}
