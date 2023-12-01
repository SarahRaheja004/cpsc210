package model;


import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;
//import model.
import model.Event;
import model.EventLog;


import java.util.List;


public class Library implements Writable {

    Book book;
    private List<Book> books;
    private List<Member> members;
    //private EventLog eventLog;

    // EFFECTS: creates a library with a list of books and a
    //          list of books
    public Library(List<Book> books, List<Member> members) {
        this.books = books;
        this.members = members;
        //eventLog = EventLog.getInstance();
    }


    // EFFECTS: Searches for a book with the specified title.
    // If found, it returns the book; otherwise, it returns null.

    public Book searchBook(String title) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;

    }

  // EFFECTS: Prints the list of available books with their titles and authors.
    public void displayAvailableBooks() {

        System.out.println("Available Books:");
        for (Book book : books) {
            if (book.getAvailable()) {
                System.out.println(book.getTitle() + "," + book.getAuthor());
            }
        }

        Event event = new Event("Books displayed: " + book.getTitle());
        EventLog.getInstance().logEvent(event);



    }


    // MODIFIES : this.books
    // EFFECTS : adds the given book to the list of books
    public void addBook(Book book) {

        books.add(book);
        //Log the event
        Event event = new Event("Book added: " + book.getTitle());
        EventLog.getInstance().logEvent(event);
    }


    // MODIFIES : this.books
    // EFFECTS: removes the book from the list of books
    public void removeBook(Book book) {
        books.remove(book);

        Event event = new Event("Book removed: " + book.getTitle());
        EventLog.getInstance().logEvent(event);
    }


    // MODIFIES: this.members
    // EFFECTS: adds the given member to the list of members
    public void addMember(Member member) {
        members.add(member);
        Event event = new Event("Member added: " + member.getName());
        EventLog.getInstance().logEvent(event);
    }

    // MODIFIES: this.members
    // EFFECTS: removes the given member from the list of members
    public void removeMember(Member member) {
        members.remove(member);

        Event event = new Event("Member removed: " + member.getName());
        EventLog.getInstance().logEvent(event);
    }


    // EFFECTS: prints the books borrowed by the member
    public void displayMembersBooks(Member member) {
        System.out.println("Hello" + member.getName() + "Books on loan: ");
        for (Book book : books) {
            if (book.getBorrowedBy() == member) {
                System.out.println(book.getTitle());
            }
        }

        Event event = new Event("Books borrowed: " + book.getTitle());
        EventLog.getInstance().logEvent(event);

    }

    // MODIFIES: this.books
    // EFFECTS: Allows a member to borrow the specified book if it's available,
    //         assigns it as borrowed, and assigns the book to the member.
    public void checkoutBook(Member member, Book book) {
        if (!book.getAvailable()) {
            System.out.println("Sorry, " + book.getTitle() + "is not available right now.");
        } else {
            book.setAvailable(false);
            book.setBorrowedBy(member);
            System.out.println(member.getName() + "," + book.getTitle());
        }
    }


    // MODIFIES: this.books
    // EFFECTS: Processes the return of a book by a member,
    // marks it as available
    public void returnBook(Member member, Book book) {
        if (book.getBorrowedBy() == member) {
            book.setAvailable(true);
            book.setBorrowedBy(null);
            System.out.println(member.getName() + " returned " + book.getTitle());
        } else {
            System.out.println("There is an error");
        }

    }

    // REQUIRES : member must be present in the list of members
    // EFFECTS: searches for the member in list of members. If found, returns the member.

    public Member searchMember(String name) {
        for (Member member : members) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }

    public List<Book> getBooks() {
        return this.books;
    }

    public List<Member> getMembers() {
        return this.members;
    }

    // referred to the sample application provided
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("books", booksToJson(books));
        jsonObject.put("members", membersToJson(members));
        return jsonObject;
    }

    private JSONArray booksToJson(List<Book> books) {
        JSONArray jsonArray = new JSONArray();
        for (Book book : books) {
            jsonArray.put(book.toJson());
        }
        return jsonArray;
    }

    private JSONArray membersToJson(List<Member> members) {
        JSONArray jsonArray = new JSONArray();
        for (Member member : members) {
            jsonArray.put(member.toJson());
        }
        return jsonArray;
    }



}
