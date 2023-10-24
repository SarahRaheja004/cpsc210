package model;

// represents a book with a given title, author,
// genre and availability

public class Book {


    Book book;
    String title;
    String author;
    String genre;
    Boolean available;
    Member borrowedBy;


    // EFFECTS : constructs a book with a given title, author name, genre and
    //           availability

    public Book(String title, String author, String genre, Boolean available) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.available = true;
        this.borrowedBy = null;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return this.genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Boolean getAvailable() {
        return this.available;
    }

    public void setAvailable(Boolean available) {

        this.available = available;
    }

    public Member getBorrowedBy() {
        return this.borrowedBy;
    }

    public void setBorrowedBy(Member borrower) {
        this.borrowedBy = borrower;
    }






}
