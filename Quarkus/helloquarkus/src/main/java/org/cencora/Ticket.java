package org.cencora;

public class Ticket {

    private Integer id;
    private String issue;
    private String raisedOn;

    // Default constructor
    public Ticket() {
    }

    // Parameterized constructor
    public Ticket(Integer id, String issue, String raisedOn) {
        this.id = id;
        this.issue = issue;
        this.raisedOn = raisedOn;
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

    public String getRaisedOn() {
        return raisedOn;
    }

    public void setRaisedOn(String raisedOn) {
        this.raisedOn = raisedOn;
    }

    // toString method for easy debugging/logging
    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", issue='" + issue + '\'' +
                ", raisedOn='" + raisedOn + '\'' +
                '}';
    }
}

