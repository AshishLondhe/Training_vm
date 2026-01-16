package org.cencora;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@QuarkusTest
class TicketResourceTest {

    @Inject
    private TicketService ticketService;

    @Test
    void testGetAllTicketsEndPoint() {
        List<Ticket> expected = ticketService.getAllTickets();
        List<Ticket> actual =
                given()
                        .when().get("/tickets/get")
                        .then()
                        .statusCode(200)
                        .extract()		//Extracts the response content
                        .as(new TypeRef<List<Ticket>>() {});	//Converts the response body into a Java object, Provides the actual type so REST Assured knows how to map JSON to Ticket
        assertEquals(expected.size(), actual.size());
        assertEquals(expected.get(0).getId(), actual.get(0).getId());
    }

    @Test
    void testGetTicketByIdEndPoint() {
        Ticket expected = ticketService.getTicketById(2).orElseThrow();

        Ticket actual =
                given()
                        .when().get("/tickets/get/2")
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(Ticket.class);
        assertEquals(expected.getId(), actual.getId());
    }

    @Test
    void saveTicket() {
        Ticket testTicket=new Ticket(101,"Sample ticket",LocalDate.now());
        Ticket actual =
                given()
                        .contentType("application/json")
                        .body(testTicket)
                        .when()
                        .post("/tickets/post")
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(Ticket.class);
        assertEquals(testTicket.getId(), actual.getId());
    }

    @Test
    void testUpdateTicketEndPoint() {
        Ticket existing = ticketService.getAllTickets().get(0);

        Ticket updated = new Ticket(existing.getId(), "Updated issue", LocalDate.now().plusDays(1));

        Ticket actual =
                given()
                        .contentType("application/json")
                        .body(updated)
                        .when()
                        .put("/tickets/put/" + existing.getId())
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(Ticket.class);

        assertEquals("Updated issue", actual.getIssue());
    }

//    @Test
//    void testDeleteTicketEndPoint() {
//        // Grab an existing ticket from DB
//        Ticket existing = ticketService.getAllTickets().get(0);
//
//        given()
//                .when()
//                .delete("/tickets/delete/" + existing.getId())
//                .then()
//                .statusCode(200)
//                .body(is("Deleted ticket with id " + existing.getId()));
//
//        Optional<Ticket> deleted = ticketService.getTicketById(existing.getId());
//        assertEquals(Optional.empty(), deleted);
//    }


}
