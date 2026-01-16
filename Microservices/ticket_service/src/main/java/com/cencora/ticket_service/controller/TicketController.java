package com.cencora.ticket_service.controller;

import com.cencora.ticket_service.client.UserServiceClient;
import com.cencora.ticket_service.model.Status;
import com.cencora.ticket_service.model.Ticket;
import com.cencora.ticket_service.model.UserDTO;
import com.cencora.ticket_service.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return ticketService.createTicket(ticket);
    }

    @GetMapping("by-id/{id}")
    public Ticket getTicket(@PathVariable Integer id) {
        return ticketService.getTicketById(id);
    }

    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @PutMapping("/{id}")
    public Ticket updateTicket(@PathVariable Integer id, @RequestBody Ticket ticket) {
        return ticketService.updateTicket(id, ticket);
    }

    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable Integer id) {
        ticketService.deleteTicket(id);
        return "Ticket deleted successfully";
    }

    @GetMapping("/status/{status}")
    public List<Ticket> getTicketsByStatus(@PathVariable Status status) {
        return ticketService.getTicketsByStatus(status);
    }

    @Autowired
    private UserServiceClient userServiceClient;

    @GetMapping("/userdto/{userId}")
    public UserDTO getUser(@PathVariable Integer userId) {
        return userServiceClient.getUserById(userId);
    }

}
