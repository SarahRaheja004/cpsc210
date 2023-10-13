package model;

import java.time.*;

public class Book {
    // creates a book with a given title, author,
    // genre and availability

    Book book;
    String title;
    String author;
    String genre;
    Boolean available;
    Member borrowedBy;


    // EFFECTS : creates a book with a given title, author name, genre and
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
        title = this.title;
    }


    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String author) {
        author = this.author;
    }

    public String getGenre() {
        return this.genre;
    }

    public void setGenre(String genre) {
        genre = this.genre;
    }

    public Boolean getAvailable() {
        return this.available;
    }

    public void setAvailable(Boolean available) {
        available = this.available;
    }

    public Member getBorrowedBy() {
        return this.borrowedBy;
    }

    public void setBorrowedBy(Member borrower) {
        borrower = this.borrowedBy;
    }




}
