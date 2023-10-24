package persistence;

import model.Member;
import model.Book;
import model.Library;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

// represents a class that reads library state from Json data stored in a file
public class JsonReader {
    private String source;

    public JsonReader(String source) {
        this.source = source;

    }

    // EFFECTS: reads Library from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Library read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseLibrary(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }


    // EFFECTS: parses library from JSON object and returns it
    private Library parseLibrary(JSONObject jsonObject) {
        List<Book> books = parseBooks(jsonObject.getJSONArray("books"));
        List<Member> members = parseMembers(jsonObject.getJSONArray("members"));
        return new Library(books, members);
    }

    private List<Book> parseBooks(JSONArray jsonArray) {
        List<Book> books = new ArrayList<>();
        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            books.add(parseBook(nextBook));
        }
        return books;
    }

    private Book parseBook(JSONObject jsonObject) {
        String title = jsonObject.getString("title");
        String author = jsonObject.getString("author");
        String genre = jsonObject.getString("genre");
        boolean available = jsonObject.getBoolean("available");
        // Assuming that "borrowedBy" is represented as a member's name (you may need to adapt this based on your data structure)
        String borrowedByName = jsonObject.optString("borrowedBy", null);

        Book book = new Book(title, author, genre, available);
        if (borrowedByName != null) {
            Member borrower = findMemberByName(borrowedByName);
            if (borrower != null) {
                book.setBorrowedBy(borrower);
            }
        }
        return book;
    }

    private List<Member> parseMembers(JSONArray jsonArray) {
        List<Member> members = new ArrayList<>();
        for (Object json : jsonArray) {
            JSONObject nextMember = (JSONObject) json;
            members.add(parseMember(nextMember));
        }
        return members;
    }


    private Member parseMember(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String contactNumber = jsonObject.getString("contactNumber");
        boolean validity = jsonObject.getBoolean("validity");

        return new Member(name, contactNumber, validity);
    }

    // Helper method to find a member by name
    private Member findMemberByName(String name) {
        // Implement your logic to find a member by name in your list of members
        // Return null if not found
        return null;
    }

}


