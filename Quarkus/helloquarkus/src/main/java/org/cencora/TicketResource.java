package org.cencora;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;

@Path("/tickets")
public class TicketResource {

    private static List<Ticket> list=new ArrayList<>();


    @POST
    @Path("/save")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public Ticket saveTicket(Ticket ticket) {
        list.add(ticket);
        return ticket;
    }

    @GET
    @Path("/get")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Ticket> getTickets() {
        return list;
    }


    @PUT
    @Path("/update/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Ticket updateTicket(@PathParam("id") int id, Ticket updatedTicket) {
        for (Ticket ticket : list) {
            if (ticket.getId() != null && ticket.getId() == id) {
                ticket.setIssue(updatedTicket.getIssue());
                ticket.setRaisedOn(updatedTicket.getRaisedOn());
                return ticket; // return updated ticket
            }
        }
        return null; // not found
    }


    @DELETE
    @Path("/delete/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public String deleteTicket(@PathParam("id") int id) {
        for (Ticket ticket : list) {
            if (ticket.getId() != null && ticket.getId() == id) {
                list.remove(ticket);
                return "Deleted ticket with id " + id;
            }
        }
        return "Ticket not found";
    }

    @GET
    @Path("/gets/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Ticket getTicketById(@PathParam("id") int id) {
        for (Ticket ticket : list) {
            if (ticket.getId() != null && ticket.getId() == id) {
                return ticket; // found
            }
        }
        return null; // not found
    }

    @GET
    @Path("/search")
    @Produces(MediaType.APPLICATION_JSON)
    public Ticket searchTicket(@QueryParam("id") int id) {
        for (Ticket ticket : list) {
            if (ticket.getId() != null && ticket.getId() == id) {
                return ticket;
            }
        }
        return null;
    }

    @GET
    @Path("/searchIssue")
    @Produces(MediaType.APPLICATION_JSON)
//    localhost:9090/tickets/searchIssue?issue=laptop issue
    public List<Ticket> searchByIssue(@QueryParam("issue") String issue) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : list) {
            if (ticket.getIssue() != null && ticket.getIssue().equalsIgnoreCase(issue)) {
                result.add(ticket);
            }
        }
        return result;
    }

}
