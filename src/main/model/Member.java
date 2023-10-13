package model;

public class Member {
    // creates a class with all the details
    // of a library member

    Member member;
    String name;
    String contactNumber;
    Boolean validity;

    public Member(String name, String contactNumber, Boolean validity) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.validity = validity;

    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        name = this.name;
    }

    public String getNumber() {
        return this.contactNumber;
    }

    public void setNumber(String contactNumber) {
        contactNumber = this.contactNumber;
    }

    public Boolean getValidity() {
        return this.validity;
    }

    public void setValidity(Boolean validity) {
        validity = this.validity;
    }
}
