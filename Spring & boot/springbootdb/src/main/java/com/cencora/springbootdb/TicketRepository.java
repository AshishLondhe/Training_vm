package com.cencora.springbootdb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class TicketRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Save ticket
    public void saveTicket(Ticket ticket) {
        if (ticket.getRaisedOn() == null) {
            ticket.setRaisedOn(java.time.LocalDateTime.now());
        }
        String sql = "INSERT INTO ticket (issue, raisedon) VALUES (?, ?)";
        jdbcTemplate.update(sql, ticket.getIssue(), Timestamp.valueOf(ticket.getRaisedOn()));
    }

    // Get all tickets
    public List<Ticket> getAllTickets() {
        String sql = "SELECT * FROM ticket";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Ticket ticket = new Ticket();
            ticket.setId(rs.getInt("id"));
            ticket.setIssue(rs.getString("issue"));
            ticket.setRaisedOn(rs.getTimestamp("raisedon").toLocalDateTime());
            return ticket;
        });
    }

    // Get ticket by ID
    public Optional<Ticket> getTicketById(int id) {
        String sql = "SELECT * FROM ticket WHERE id = ?";
        List<Ticket> tickets = jdbcTemplate.query(sql, (rs, rowNum) -> {
            Ticket ticket = new Ticket();
            ticket.setId(rs.getInt("id"));
            ticket.setIssue(rs.getString("issue"));
            ticket.setRaisedOn(rs.getTimestamp("raisedon").toLocalDateTime());
            return ticket;
        }, id);

        return tickets.isEmpty() ? Optional.empty() : Optional.of(tickets.get(0));
    }

    // Update ticket
    public void updateTicket(Ticket ticket) {
        String sql = "UPDATE ticket SET issue = ?, raisedon = ? WHERE id = ?";
        jdbcTemplate.update(sql, ticket.getIssue(), Timestamp.valueOf(ticket.getRaisedOn()), ticket.getId());
    }

    // Delete ticket
    public void deleteTicket(int id) {
        String sql = "DELETE FROM ticket WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    // Get tickets by date
    public List<Ticket> getTicketsByDate(LocalDate date) {
        String sql = "SELECT * FROM ticket WHERE DATE(raisedon) = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Ticket ticket = new Ticket();
            ticket.setId(rs.getInt("id"));
            ticket.setIssue(rs.getString("issue"));
            ticket.setRaisedOn(rs.getTimestamp("raisedon").toLocalDateTime());
            return ticket;
        }, Date.valueOf(date));  // ✅ Convert LocalDate to java.sql.Date
    }
}
