package com.cencora.ticket_service.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String issue;

    private LocalDate raisedOn;

    private Integer assignedTo;

    private LocalDate assignedOn;

    private LocalDate closedOn;

    @Enumerated(EnumType.STRING)
    private Status status;

    public Ticket() {}

    public Ticket(Integer id, String issue, LocalDate raisedOn, Integer assignedTo,
                  LocalDate assignedOn, LocalDate closedOn, Status status) {
        this.id = id;
        this.issue = issue;
        this.raisedOn = raisedOn;
        this.assignedTo = assignedTo;
        this.assignedOn = assignedOn;
        this.closedOn = closedOn;
        this.status = status;
    }

    // Getters & Setters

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

    public LocalDate getRaisedOn() {
        return raisedOn;
    }

    public void setRaisedOn(LocalDate raisedOn) {
        this.raisedOn = raisedOn;
    }

    public Integer getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(Integer assignedTo) {
        this.assignedTo = assignedTo;
    }

    public LocalDate getAssignedOn() {
        return assignedOn;
    }

    public void setAssignedOn(LocalDate assignedOn) {
        this.assignedOn = assignedOn;
    }

    public LocalDate getClosedOn() {
        return closedOn;
    }

    public void setClosedOn(LocalDate closedOn) {
        this.closedOn = closedOn;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
