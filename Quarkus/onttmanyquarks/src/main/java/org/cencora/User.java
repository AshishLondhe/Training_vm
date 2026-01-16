package org.cencora;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String issue;

    private LocalDate raisedOn;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<TicketRaised> tickets;

    public User() {}

    public User(String issue, LocalDate raisedOn) {
        this.issue = issue;
        this.raisedOn = raisedOn;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public List<TicketRaised> getTickets() {
        return tickets;
    }

    public void setTickets(List<TicketRaised> tickets) {
        this.tickets = tickets;
    }
}

