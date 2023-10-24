package persistence;

import model.Book;
import model.Library;
import model.Member;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.List;

public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs a writer to write to the specified destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens the writer; throws FileNotFoundException if the destination file cannot be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of the library to the file
    public void write(Library library) {
        JSONObject jsonLibrary = libraryToJson(library);
        saveToFile(jsonLibrary.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes the writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes a string to the file
    private void saveToFile(String json) {
        writer.print(json);
    }

    // EFFECTS: converts a Library object to a JSON representation
    private JSONObject libraryToJson(Library library) {
        JSONObject jsonLibrary = new JSONObject();
        jsonLibrary.put("books", booksToJson(library.getBooks()));
        jsonLibrary.put("members", membersToJson(library.getMembers()));
        return jsonLibrary;
    }

    // EFFECTS: converts a list of books to a JSON array
    private JSONArray booksToJson(List<Book> books) {
        JSONArray jsonArray = new JSONArray();
        for (Book book : books) {
            jsonArray.put(bookToJson(book));
        }
        return jsonArray;
    }

    // EFFECTS: converts a book to a JSON object
    private JSONObject bookToJson(Book book) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("title", book.getTitle());
        jsonObject.put("author", book.getAuthor());
        jsonObject.put("genre", book.getGenre());
        jsonObject.put("available", book.getAvailable());
        if (book.getBorrowedBy() != null) {
            jsonObject.put("borrowedBy", book.getBorrowedBy().getName()); // Assuming name is used for identification
        }
        return jsonObject;
    }

    // EFFECTS: converts a list of members to a JSON array
    private JSONArray membersToJson(List<Member> members) {
        JSONArray jsonArray = new JSONArray();
        for (Member member : members) {
            jsonArray.put(memberToJson(member));
        }
        return jsonArray;
    }

    // EFFECTS: converts a member to a JSON object
    private JSONObject memberToJson(Member member) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", member.getName());
        jsonObject.put("contactNumber", member.getNumber());
        jsonObject.put("validity", member.getValidity());
        return jsonObject;
    }
}
