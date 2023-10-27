package persistence;

import org.json.JSONObject;
// Citation: referred to Writable in JsonSerialization demo

public interface Writable {
    // EFFECTS: returns this as a JSON object
    JSONObject toJson();
}


