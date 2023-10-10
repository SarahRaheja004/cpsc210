package model;

import java.time.*;
import java.util.List;

public class Member {
    // creates a class with all the details
    // of a library member

    Member member;
    String Name;
    String contactNumber;
    Boolean validity;


    public Member(String name, String contactNumber, LocalDate validity) {
        this.Name = name;
        this.contactNumber = contactNumber;
        this.validity = true;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        name = this.Name;
    }


    public String getNumber() {
        return this.contactNumber;
    }

    public void setNumber(String number) {
         number = this.contactNumber;
    }

    public Boolean getValidity() {
        return this.validity;
    }

    public void setValidity(Boolean validity) {
       validity = this.validity;
    }





}
