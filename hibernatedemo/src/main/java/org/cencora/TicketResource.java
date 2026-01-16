package org.cencora;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Optional;

@Path("/tickets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TicketResource {

    @Inject
    private TicketService ticketService;

    @Path("/get")
    @GET
//    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllTickets() {
        List<Ticket>list= ticketService.getAllTickets();
        return Response.ok(list).build();
    }

    @Path("/get/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTicketById(@PathParam("id")int id) {
        Optional<Ticket> ticket=ticketService.getTicketById(id);
        return Response.ok(ticket.isPresent()?ticket.get():Response.Status.NO_CONTENT).build();
    }

    @Path("/post")
    @POST
    @Transactional
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response saveTicket(Ticket ticket) {
        return Response.ok(ticketService.saveTicket(ticket)).build();
    }

    // ✅ Update ticket by id
    @PUT
    @Path("/put/{id}")
    @Transactional
    public Ticket updateTicket(@PathParam("id") int id, Ticket updatedTicket) {
        return ticketService.updateTicket(id, updatedTicket)
                .orElseThrow(() -> new WebApplicationException("Ticket not found", Response.Status.NOT_FOUND));
    }

//    @DELETE
//    @Path("/delete/{id}")
//    @Transactional
//    @Produces(MediaType.TEXT_PLAIN)
//    public String deleteTicket(@PathParam("id") int id) {
//        boolean deleted = ticketService.deleteTicket(id);
//        if (deleted) {
//            return "Deleted ticket with id " + id;
//        } else {
//            throw new WebApplicationException("Ticket not found", Response.Status.NOT_FOUND);
//        }
//    }

//    @Inject
//    TicketRepository ticketRepository;

//    ********* using panche ()class ticket extends pancheEntity)****

//     ✅ Save ticket
//    @POST
//    @Path("/save")
//    @Transactional
//    public Ticket saveTicket(Ticket ticket) {
//        return ticket;//pancheEntity
//    }


    // ✅ Get all tickets
//    @GET
//    @Path("/get")
//    public List<Ticket> getTickets() {
//        return Ticket.listAll(); //because on pancheEntitybase
//    }


//     ********************** using entity manager*************************

//    @PersistenceContext
//    EntityManager entityManager;//useful no need create object and all easy to do& no need if pancheEntirybase is used


//    @POST
//    @Path("/save")
//    @Transactional
//    public Ticket saveTicket(Ticket ticket) {
//        entityManager.persist(ticket);
//        return ticket;//pancheEntity
//    }

//    @GET
//    @Path("/get")
//    public List<Ticket> getTickets() {
//        return entityManager.createQuery("SELECT t FROM Ticket t", Ticket.class)
//                .getResultList();
//    }

    //using Ticket Repository @GET
//        @Path("/{id}")
//        public Ticket getTicketById(@PathParam("id") Integer id) {
//            return ticketRepository.findById(id);
//        }


    // ✅ Update ticket by id (PathParam)
//    @PUT
//    @Path("put/{id}")
//    @Transactional
//    public Ticket updateTicket(@PathParam("id") Integer id, Ticket updatedTicket) {
//        Ticket ticket = entityManager.find(Ticket.class, id);
//        if (ticket != null) {
//            ticket.setIssue(updatedTicket.getIssue());
//            ticket.setRaisedon(updatedTicket.getRaisedon());
//            entityManager.merge(ticket);
//        }
//        return ticket; // returns null if not found
//    }
//
//    // ✅ Delete ticket by id (PathParam)
//    @DELETE
//    @Path("delete/{id}")
//    @Transactional
//    public String deleteTicket(@PathParam("id") Integer id) {
//        Ticket ticket = entityManager.find(Ticket.class, id);
//        if (ticket != null) {
//            entityManager.remove(ticket);
//            return "Deleted ticket with id " + id;
//        }
//        return "Ticket not found";
//    }
//
//    // ✅ Search ticket by id (PathParam)
//    @GET
//    @Path("get/{id}")
//    public Response getTicketById(@PathParam("id") Integer id) {
//        Ticket ticket = entityManager.find(Ticket.class, id);
//        if (ticket == null) {
//            return Response.status(Response.Status.NOT_FOUND)
//                    .entity("Ticket with id " + id + " not found")
//                    .build();
//        }
//        return Response.ok(ticket).build();
//    }
//
//    // ✅ Search tickets by issue (QueryParam)
//    @GET
//    @Path("/search")
//    public List<Ticket> searchByIssue(@QueryParam("issue") String issue) {
//        return entityManager.createQuery(
//                        "SELECT t FROM Ticket t WHERE LOWER(t.issue) = LOWER(:issue)", Ticket.class)
//                .setParameter("issue", issue)
//                .getResultList();
//    }
}
