package com.cenocora.otomapping.model;

import jakarta.persistence.*;

@Entity
@Table(name="investorprofile")
public class InvestorProfile {

    @Id
//    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;
    private String name;
    private String mobileNumber;
    private String mail;

    // Default constructor
    public InvestorProfile() {
    }

    // Parameterized constructor
    public InvestorProfile(int id, String name, String mail, String mobileNumber) {
        this.id = id;
        this.name = name;
        this.mail = mail;
        this.mobileNumber = mobileNumber;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    // toString method
    @Override
    public String toString() {
        return "InvestorProfile{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", mail='" + mail + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }
}
