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
    private List<Member> members;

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

    private Library parseLibrary(JSONObject jsonObject) {

        Library library = new Library(new ArrayList<>(), new ArrayList<>());
        addBooks(library, jsonObject);
        addMembers(library, jsonObject);
        return library;
    }

    private void addBooks(Library library, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("books");
        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            addBook(library, nextBook);

        }
    }

    private void addBook(Library library, JSONObject jsonObject) {
        String title = jsonObject.getString("title");
        String author = jsonObject.getString("author");
        String genre = jsonObject.getString("genre");
        Boolean available = jsonObject.getBoolean("true");
        //Member borrowedBy = jsonObject.getM
        Book book = new Book(title, author, genre, available);
        library.addBook(book);

    }

    private void addMembers(Library library, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("members");
        for (Object json : jsonArray) {
            JSONObject nextMember = (JSONObject) json;
            addMember(library, nextMember);

        }
    }

    private void addMember(Library library, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String number = jsonObject.getString("number");
        Boolean validity = jsonObject.getBoolean("true");
        Member member = new Member(name, number, validity);
        library.addMember(member);

    }
}


//    // EFFECTS: parses library from JSON object and returns it
//    private Library parseLibrary(JSONObject jsonObject) {
//        List<Book> books = parseBooks(jsonObject.getJSONArray("books"));
//        List<Member> members = parseMembers(jsonObject.getJSONArray("members"));
//        return new Library(books, members);
//    }
//
//    private List<Book> parseBooks(JSONArray jsonArray) {
//        List<Book> books = new ArrayList<>();
//        for (Object json : jsonArray) {
//            JSONObject nextBook = (JSONObject) json;
//            books.add(parseBook(nextBook));
//        }
//        return books;
//    }
//
//    private Book parseBook(JSONObject jsonObject) {
//        String title = jsonObject.getString("title");
//        String author = jsonObject.getString("author");
//        String genre = jsonObject.getString("genre");
//        boolean available = jsonObject.getBoolean("available");
//
//        String borrowedByName = jsonObject.optString("borrowedBy", null);
//
//        Book book = new Book(title, author, genre, available);
//        if (borrowedByName != null) {
//            Member borrower = findMemberByName(borrowedByName);
//            if (borrower != null) {
//                book.setBorrowedBy(borrower);
//            }
//        }
//        return book;
//    }
//
//    private List<Member> parseMembers(JSONArray jsonArray) {
//        List<Member> members = new ArrayList<>();
//        for (Object json : jsonArray) {
//            JSONObject nextMember = (JSONObject) json;
//            members.add(parseMember(nextMember));
//        }
//        return members;
//    }
//
//
//    private Member parseMember(JSONObject jsonObject) {
//        String name = jsonObject.getString("name");
//        String contactNumber = jsonObject.getString("contactNumber");
//        boolean validity = jsonObject.getBoolean("validity");
//
//        return new Member(name, contactNumber, validity);
//    }
//
//    private Member findMemberByName(String name) {
//        for (Member member : members) {
//            if (member.getName().equalsIgnoreCase(name)) {
//                return member; // Member with the matching name found
//            }
//        }
//        return null; // Member with the specified name not found
//    }
//
//}
//

