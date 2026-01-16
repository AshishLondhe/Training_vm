package com.cencora.springbootdb;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public void createTicket(Ticket ticket) {
        ticketRepository.saveTicket(ticket);
    }

    public List<Ticket> fetchAllTickets() {
        return ticketRepository.getAllTickets();
    }

    public Ticket fetchTicketById(int id) {
        Optional<Ticket> ticket = ticketRepository.getTicketById(id);
        return ticket.orElse(null);
    }

    public boolean updateTicket(int id, Ticket ticket) {
        Optional<Ticket> existing = ticketRepository.getTicketById(id);
        if (existing.isEmpty()) {
            return false;
        }
        ticket.setId(id);
        ticketRepository.updateTicket(ticket);
        return true;
    }

    public boolean deleteTicket(int id) {
        Optional<Ticket> existing = ticketRepository.getTicketById(id);
        if (existing.isEmpty()) {
            return false;
        }
        ticketRepository.deleteTicket(id);
        return true;
    }

    public List<Ticket> fetchTicketsByDate(LocalDate date) {
        return ticketRepository.getTicketsByDate(date);
    }
}
