package model;

import model.Book;



import java.lang.reflect.Member;
import java.util.List;

public class Library {

    Book book;
    private List<Book> books;
    private List<Member> members;




    // constructor
    public Library(List<Book> books, List<Member> members) {
        this.books = books;
        this.members = members;

    }


    // search for a book with the title
    public Book searchBook(String title) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null; // Book not found

    }

    // returns the books available in the library
    public void displayAvailableBooks() {

        System.out.println("Available Books:");
        for (Book book : books) {
            if (book.getAvailable()) {
                System.out.println(book.getTitle() + "," + book.getAuthor());
            }
        }

    }


}
