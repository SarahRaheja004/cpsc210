package model;

import org.json.JSONObject;
import persistence.Writable;

// creates a member with a name, contact number
// and the status of validity of membership
public class Member implements Writable {


    Member member;
    String name;
    String contactNumber;
    Boolean validity;

    // EFFECTS: constructs a member with a name, contactNum

    public Member(String name, String contactNumber, Boolean validity) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.validity = validity;

    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return this.contactNumber;
    }

    public void setNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public Boolean getValidity() {
        return this.validity;
    }

    public void setValidity(Boolean validity) {
        this.validity = validity;
    }

// referred to the sample application provided
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        jsonObject.put("contactNumber", contactNumber);
        jsonObject.put("validity", validity);

        return jsonObject;
    }
}
