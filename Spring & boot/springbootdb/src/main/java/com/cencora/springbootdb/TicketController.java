package com.cencora.springbootdb;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<Ticket> getTickets() {
        return ticketService.fetchAllTickets();
    }

    @GetMapping("get/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable int id) {
        Ticket ticket = ticketService.fetchTicketById(id);
        return ticket != null ? ResponseEntity.ok(ticket) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<String> postTicket(@RequestBody Ticket ticket) {
        ticketService.createTicket(ticket);
        return ResponseEntity.ok("Ticket created successfully!");
    }

    @PutMapping("put/{id}")
    public ResponseEntity<String> updateTicket(@PathVariable int id, @RequestBody Ticket ticket) {
        boolean updated = ticketService.updateTicket(id, ticket);
        return updated ? ResponseEntity.ok("Ticket updated successfully!") : ResponseEntity.notFound().build();
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteTicket(@PathVariable int id) {
        boolean deleted = ticketService.deleteTicket(id);
        return deleted ? ResponseEntity.ok("Ticket deleted successfully!") : ResponseEntity.notFound().build();
    }

    @GetMapping("get/by-date")
    public List<Ticket> getTicketsByDate(@RequestParam String date) {
        LocalDate parsedDate = LocalDate.parse(date); // yyyy-MM-dd
        return ticketService.fetchTicketsByDate(parsedDate);
    }
}
