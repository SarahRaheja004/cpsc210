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
//Citation: referred to JsonReader in JsonSerialization demo
// represents a class that reads library state from Json data stored in a file

public class JsonReader  {
    private String source;

    // Represents a reader that reads workroom from JSON data stored in file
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

    // EFFECTS: parses Library from JSON object and returns it
    private Library parseLibrary(JSONObject jsonObject) {

        Library library = new Library(new ArrayList<>(), new ArrayList<>());
        addBooks(library, jsonObject);
        addMembers(library, jsonObject);
        return library;
    }

    // MODIFIES: library
    // EFFECTS: parses books from JSON object and adds them to Library
    private void addBooks(Library library, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("books");
        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            addBook(library, nextBook);

        }
    }

    // MODIFIES: library
    // EFFECTS: parses book from JSON object and adds it to library
    private void addBook(Library library, JSONObject jsonObject) {
        String title = jsonObject.getString("title");
        String author = jsonObject.getString("author");
        String genre = jsonObject.getString("genre");
        Boolean available = Boolean.valueOf(jsonObject.getBoolean("available"));
        //Member borrowedBy = Member.valueOf()
        Book book = new Book(title, author, genre, available);
        library.addBook(book);

    }

    // MODIFIES: library
    // EFFECTS: parses members from JSON object and adds it to Library
    private void addMembers(Library library, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("members");
        for (Object json : jsonArray) {
            JSONObject nextMember = (JSONObject) json;
            addMember(library, nextMember);

        }
    }

    // MODIFIES: library
    // EFFECTS: parses member from JSON object and adds it to library
    private void addMember(Library library, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String number = jsonObject.getString("contactNumber");
        Boolean validity = Boolean.valueOf(jsonObject.getBoolean("validity"));
        Member member = new Member(name, number, validity);
        library.addMember(member);

    }
}



