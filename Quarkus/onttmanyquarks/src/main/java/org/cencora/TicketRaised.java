package org.cencora;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "tickets_raised")
public class TicketRaised {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ticketTitle;

    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")   // foreign key column
    @JsonIgnore
    private User user;

    public TicketRaised() {}

    public TicketRaised(String ticketTitle, String status, User user) {
        this.ticketTitle = ticketTitle;
        this.status = status;
        this.user = user;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTicketTitle() {
        return ticketTitle;
    }

    public void setTicketTitle(String ticketTitle) {
        this.ticketTitle = ticketTitle;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }



    // Getters and Setters
}

