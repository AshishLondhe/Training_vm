package com.cencora.springbootdb;

import java.time.LocalDateTime;

public class Ticket {

    private int id;
    private String issue;
    private LocalDateTime raisedOn;

    public Ticket() {}

    public Ticket(String issue) {
        this.issue = issue;
        this.raisedOn = LocalDateTime.now();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIssue() { return issue; }
    public void setIssue(String issue) { this.issue = issue; }

    public LocalDateTime getRaisedOn() { return raisedOn; }
    public void setRaisedOn(LocalDateTime raisedOn) { this.raisedOn = raisedOn; }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", issue='" + issue + '\'' +
                ", raisedOn=" + raisedOn +
                '}';
    }
}
