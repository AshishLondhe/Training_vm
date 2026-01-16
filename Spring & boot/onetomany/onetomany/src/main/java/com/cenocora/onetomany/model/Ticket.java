package com.cenocora.onetomany.model;



import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name="tables")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String issue;
    private LocalDate issuedOn;


    @ManyToOne   //for bidirectional
    private User user;

    // Default constructor
    public Ticket() {
    }


    // Parameterized constructor
    public Ticket( String issue, LocalDate issuedOn) {
//        this.id = id;
        this.issue = issue;
        this.issuedOn = issuedOn;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public LocalDate getIssuedOn() {
        return issuedOn;
    }

    public void setIssuedOn(LocalDate issuedOn) {
        this.issuedOn = issuedOn;
    }

    // toString method
    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", issue='" + issue + '\'' +
                ", issuedOn=" + issuedOn +
                '}';
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
