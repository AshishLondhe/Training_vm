package org.cencora;


import org.cencora.User;
import org.cencora.TicketRaised;
import org.cencora.UserRepository;
import org.cencora.TicketRaisedRepository;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.time.LocalDate;
import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserRepository userRepo;

    @Inject
    TicketRaisedRepository ticketRepo;

    @POST
    @Transactional
    public User createUser(User user) {
        user.setRaisedOn(LocalDate.now());
        userRepo.persist(user);
        return user;
    }

    @POST
    @Path("/{userId}/tickets")
    @Transactional
    public TicketRaised createTicket(@PathParam("userId") Long userId, TicketRaised ticket) {
        User user = userRepo.findById(userId);
        ticket.setUser(user);
        ticketRepo.persist(ticket);
        return ticket;
    }

    @GET
    @Path("/{userId}/tickets")
    public List<TicketRaised> getTickets(@PathParam("userId") Long userId) {
        return ticketRepo.list("user.id", userId);
    }
}

