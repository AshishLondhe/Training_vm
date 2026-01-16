package org.cencora;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TicketService {

    @Inject
    private TicketRepository ticketRepository;

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll().list();
    }

    public Optional<Ticket> getTicketById(int id) {
        Optional<Ticket> ticket=ticketRepository.findByIdOptional((long)id);
        return ticket.filter(t->t.getId()==id);
    }

    public Ticket saveTicket(Ticket ticket) {
        ticketRepository.persist(ticket);
        return ticket;
    }



    // ✅ Update ticket by id
    @Transactional
    public Optional<Ticket> updateTicket(int id, Ticket updatedTicket) {
        return ticketRepository.findByIdOptional((long) id).map(ticket -> {
            ticket.setIssue(updatedTicket.getIssue());
            ticket.setRaisedon(updatedTicket.getRaisedon());
            // Panache tracks changes automatically, no need to persist again
            return ticket;
        });
    }

    // ✅ Delete ticket by id
//    @Transactional
//    public boolean deleteTicket(int id) {
//        return ticketRepository.deleteById((long) id);
//    }

}
