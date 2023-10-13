package model;

import java.util.List;

public class Library {

    Book book;
    private List<Book> books;
    private List<Member> members;

    // EFFECTS: creates a library with a list of books and a
    //          list of books
    public Library(List<Book> books, List<Member> members) {
        this.books = books;
        this.members = members;
    }

    // REQUIRES: title is not equal to null
    // EFFECTS : looks for a book with the given title, if found
    //           returns book otherwise returns null

    public Book searchBook(String title) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null; // Book not found

    }

  // EFFECTS : displays the books available in the library
    public void displayAvailableBooks() {

        System.out.println("Available Books:");
        for (Book book : books) {
            if (book.getAvailable()) {
                System.out.println(book.getTitle() + "," + book.getAuthor());
            }
        }

    }

    // REQUIRES : number of books > 1
    // MODIFIES : this
    // EFFECTS : adds the given book to the list of books
    public void addBook(Book book) {
        books.add(book);
    }

    // REQUIRES: list of books is not empty
    // MODIFIES : this
    // EFFECTS: removes the book from the list of books
    public void removeBook(Book book) {
        books.remove(book);
    }


    // MODIFIES: this
    // EFFECTS: adds the given member to the list of members
    public void addMember(Member member) {
        members.add(member);
    }

    // MODIFIES: this
    // EFFECTS: removes the given member from the list of members
    public void removeMember(Member member) {
        members.remove(member);
    }


    // EFFECTS: displays the books borrowed by the member
    public void displayMembersBooks(Member member) {
        System.out.println("Hello" + member.getName() + "Books on loan: ");
        for (Book book : books) {
            if (book.getBorrowedBy() == member) {
                System.out.println(book.getTitle());
            }
        }

    }

   // EFFECTS: checks out the book for member if available
    public void checkoutBook(Member member, Book book) {
        if (!book.getAvailable()) {
            System.out.println("Sorry, " + book.getTitle() + "is not available right now.");
        } else {
            book.setAvailable(false);
            book.setBorrowedBy(member);
            System.out.println(member.getName() + "," + book.getTitle());
        }
    }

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
