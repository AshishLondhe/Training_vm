package com.cencora.ticket_service.service;

import com.cencora.ticket_service.model.Status;
import com.cencora.ticket_service.model.Ticket;
import java.util.List;

public interface TicketService {

    Ticket createTicket(Ticket ticket);

    Ticket getTicketById(Integer id);

    List<Ticket> getAllTickets();

    Ticket updateTicket(Integer id, Ticket ticket);

    void deleteTicket(Integer id);

    List<Ticket> getTicketsByStatus(Status status);

//    List<Ticket> findByCreatedBy(Integer id);
}
