package persistence;

import model.Book;
import model.Member;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    // referred to JsonTest in JsonSerialization demo
    protected void checkBook(String title, String author, String genre, boolean available, Book book) {
        assertEquals(title, book.getTitle());
        assertEquals(author, book.getAuthor());
        assertEquals(genre, book.getGenre());
        assertEquals(available, book.getAvailable());
    }

    protected void checkMember(String name, String contactNumber, boolean validity, Member member) {
        assertEquals(name, member.getName());
        assertEquals(contactNumber, member.getNumber());
        assertEquals(validity, member.getValidity());
    }
}






