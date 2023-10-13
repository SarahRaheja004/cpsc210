package model;

// creates a member with a name, contact number
// and the status of validity of membership
public class Member {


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
}
