package com.cencora.ticket_service.service;

import com.cencora.ticket_service.model.Status;
import com.cencora.ticket_service.model.Ticket;
import com.cencora.ticket_service.repository.TicketRepository;
import com.cencora.ticket_service.service.TicketService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public Ticket getTicketById(Integer id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Ticket updateTicket(Integer id, Ticket ticket) {
        Ticket existing = getTicketById(id);

        existing.setIssue(ticket.getIssue());
        existing.setRaisedOn(ticket.getRaisedOn());
        existing.setAssignedTo(ticket.getAssignedTo());
        existing.setAssignedOn(ticket.getAssignedOn());
        existing.setClosedOn(ticket.getClosedOn());
        existing.setStatus(ticket.getStatus());

        return ticketRepository.save(existing);
    }

    @Override
    public void deleteTicket(Integer id) {
        ticketRepository.deleteById(id);
    }

    @Override
    public List<Ticket> getTicketsByStatus(Status status) {
        return ticketRepository.findByStatus(status);
    }


//    public List<Ticket> findTicketsRaisedByUser(Integer userId) {
//        return ticketRepository.findByCreatedBy(userId);
//    }

}
