package org.cencora;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDateTime;

@Path("/greeting")
public class GreetingResource {
    @Inject
    GreetingService greetingService;

    @Inject
    DateTimeService dateTimeService;

    @GET
    @Path("/hello")
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
//        return "Hello from Quarkus REST";
//        return greetingService.hello();
        return dateTimeService.dateTimee();
    }



    @Path("/datetime")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String dateTime() {return LocalDateTime.now().toString();}

//    @GET
//    @Path("/dateT")
//    @Produces(MediaType.TEXT_PLAIN)
//    public String dateT() {
////        return "Hello from Quarkus REST";
//        return DateTimeService.dateTimee();
//    }


}
