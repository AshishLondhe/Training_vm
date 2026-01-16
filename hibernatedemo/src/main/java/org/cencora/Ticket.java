package org.cencora;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Ticket {
    @Id
    private int id;
    private String issue;
    private LocalDate raisedon;  // ✅ lowercase field name

    // Default constructor
    public Ticket() {
    }

    // Parameterized constructor
    public Ticket(Integer id, String issue, LocalDate raisedon) {
        this.id = id;
        this.issue = issue;
        this.raisedon = raisedon;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public LocalDate getRaisedon() {
        return raisedon;
    }

    public void setRaisedon(LocalDate raisedon) {
        this.raisedon = raisedon;
    }

    // toString method for easy debugging/logging
    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", issue='" + issue + '\'' +
                ", raisedon=" + raisedon +
                '}';
    }
}
