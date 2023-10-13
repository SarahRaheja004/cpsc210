package model;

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

    // adding a new book to the library
    public void addBook(Book book) {
        books.add(book);
    }

    // removing a book from the library
    public void removeBook(Book book) {
        books.remove(book);
    }

    // adding members to the system
    public void addMember(Member member) {
        members.add(member);
    }

    // removing member from the system
    public void removeMember(Member member) {
        members.remove(member);
    }

    // show books borrowed by the Member
    public void displayMembersBooks(Member member) {
        System.out.println("Hello" + member.getName() + "Books on loan: ");
        for (Book book : books) {
            if (book.getBorrowedBy() == member) {
                System.out.println(book.getTitle());
            }
        }

    }

    // checkout the borrowed book
    public void checkoutBook(Member member, Book book) {
        if (!book.getAvailable()) {
            System.out.println("Sorry, " + book.getTitle() + "is not available right now.");
        } else {
            book.setAvailable(false);
            book.setBorrowedBy(member);
            System.out.println(member.getName() + "," + book.getTitle());
        }
    }

    // return a book

    public void returnBook(Member member, Book book) {
        if (book.getBorrowedBy() == member) {
            book.setAvailable(true);
            book.setBorrowedBy(null);
            System.out.println(member.getName() + " returned " + book.getTitle());
        } else {
            System.out.println("There is an error");
        }

    }

    public Member searchMember(String name) {
        for (Member member : members) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }



}
