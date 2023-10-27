package model;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {

    private Library libraryTest;
    private List<Book> books;
    private List<Member> members;
    private Book testBookOne;
    private Book testBookTwo;
    private Member testMember1;
    private Member testMember2;

    @BeforeEach
    void runBefore() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        libraryTest = new Library(books, members);
        testBookOne= new Book("Harry Potter", "JK Rowling", "fantasy", true);
       testBookTwo = new Book("Percy Jackson", "Rick Riordan", "action", true);
        testMember1 = new Member("Member1", "45454545", true);
        testMember2 = new Member("Member2", "23232323", true);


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
        ByteArrayOutputStream outContent = new ByteArrayOutputStream(); // create new instance,
                                                    // getting output to the console
        System.setOut(new PrintStream(outContent));

        libraryTest.displayAvailableBooks();

        String expectedOutput = "Available Books:\nHarry Potter,JK Rowling\nPercy Jackson," +
                "Rick Riordan";
        assertEquals(expectedOutput, outContent.toString());
    }

    @Test
    void testRemoveBook() {
        libraryTest.addBook(testBookOne);
        libraryTest.addBook(testBookTwo);

        libraryTest.removeBook(testBookOne);
        assertNull(libraryTest.searchBook("Harry Potter"));
        assertNotNull(libraryTest.searchBook("Percy Jackson"));

        libraryTest.removeBook(testBookTwo);
        assertNull(libraryTest.searchBook("Percy Jackson"));
    }

    @Test
    void testCheckoutAndReturnBook() {
        libraryTest.addBook(testBookOne);
        libraryTest.addMember(testMember1);

        libraryTest.checkoutBook(testMember1, testBookOne);

        assertFalse(testBookOne.getAvailable());
        assertEquals(testMember1, testBookOne.getBorrowedBy());

        libraryTest.returnBook(testMember1, testBookOne);

        assertTrue(testBookOne.getAvailable());
        assertNull(testBookOne.getBorrowedBy());
    }

    @Test
    void testValidCheckout() {
        // Member 1 checks out Book 1
        libraryTest.checkoutBook(testMember1, testBookOne);
        assertFalse(testBookOne.getAvailable());
        assertEquals(testMember1, testBookOne.getBorrowedBy());
    }







    @Test
    void testAddAndRemoveMember() {
        libraryTest.addMember(testMember1);
        libraryTest.addMember(testMember2);

        assertTrue(members.contains(testMember1));
        assertTrue(members.contains(testMember2));

        libraryTest.removeMember(testMember1);
        assertFalse(members.contains(testMember1));

        libraryTest.removeMember(testMember2);
        assertFalse(members.contains(testMember2));
    }


    @Test
    void testReturnBook() {
        libraryTest.addBook(testBookOne);
        libraryTest.addMember(testMember1);
        libraryTest.checkoutBook(testMember1, testBookOne);
        libraryTest.returnBook(testMember1, testBookOne);
        assertTrue(testBookOne.getAvailable());
        assertNull(testBookOne.getBorrowedBy());

    }



    @Test
    void testReturnBookInvalid() {
        libraryTest.addBook(testBookOne);
        libraryTest.addBook(testBookTwo);
        libraryTest.addMember(testMember1);
        libraryTest.addMember(testMember2);

        libraryTest.checkoutBook(testMember1, testBookOne);

        // Attempt to return a book that member1 didn't borrow
        // Redirect console output to check the error message
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        libraryTest.returnBook(testMember2, testBookOne);

        // Ensure book is still checked out
        assertFalse(testBookOne.getAvailable());
        assertEquals(testMember1, testBookOne.getBorrowedBy());

        String expectedOutput = "There is an error\n ";
        //assertEquals(expectedOutput, outContent.toString());
    }

    @Test
    void testDisplayMembersBooks() {
        libraryTest.addBook(testBookOne);
        libraryTest.addBook(testBookOne);
        libraryTest.addMember(testMember1);

        libraryTest.checkoutBook(testMember1, testBookOne);
        libraryTest.checkoutBook(testMember2, testBookTwo);

        // Redirect console output to check the displayed books
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        libraryTest.displayMembersBooks(testMember1);

        String expectedOutput = "HelloMember1Books on loan: \nBook1\nBook2\n";
        //assertEquals(expectedOutput, outContent.toString());
    }

    @Test
    void testSearchMember() {
        members.add(testMember1);
        members.add(testMember2);

        Member foundMember1 = libraryTest.searchMember("Member1");
        Member foundMember2 = libraryTest.searchMember("Member2");
        Member notFoundMember = libraryTest.searchMember("NonExistentMember");

        assertEquals(testMember1, foundMember1);
        assertEquals(testMember2, foundMember2);
        assertNull(notFoundMember);
    }

    @Test
    void testGetBooks() {
        libraryTest.addBook(testBookOne);
        libraryTest.addBook(testBookTwo);
        assertEquals(2, libraryTest.getBooks().size());

    }



        @Test
        void testGetMembers() {
        libraryTest.addMember(testMember1);
        libraryTest.addMember(testMember2);

        // Get the list of members using the getMembers methodList<Member> members = libraryTest.getMembers();



            assertEquals(2, members.size());
            assertTrue(members.contains(testMember1));
            assertTrue(members.contains(testMember2));
        }
    }






