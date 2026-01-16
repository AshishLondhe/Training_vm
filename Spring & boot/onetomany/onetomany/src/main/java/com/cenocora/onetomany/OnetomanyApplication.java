package com.cenocora.onetomany;

import com.cenocora.onetomany.Repository.TicketRepository;
import com.cenocora.onetomany.Repository.UserRepository;
import com.cenocora.onetomany.model.Ticket;
import com.cenocora.onetomany.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.Arrays;

@SpringBootApplication
public class OnetomanyApplication implements CommandLineRunner {
    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    public static void main(String[] args) {

        SpringApplication.run(OnetomanyApplication.class, args);
    }


    public void run(String... args) throws Exception {
        Ticket ticket1 = new Ticket("Login issue", LocalDate.of(2025, 12, 1));
        Ticket ticket2 = new Ticket("Payment failure", LocalDate.of(2025, 12, 2));
        Ticket ticket3 = new Ticket("Page not loading", LocalDate.of(2025, 12, 3));

        User user1 = new User("user1", "password1");
        User user2 = new User("user2", "password2");

        // Assign tickets to user2
        ticket1.setUser(user2);
        ticket2.setUser(user2);
        ticket3.setUser(user2);
        user2.setTickets(Arrays.asList(ticket1, ticket2, ticket3));

        // Save users
        userRepository.save(user1);
        userRepository.save(user2);

        // Query tickets
        ticketRepository.findAll().forEach(ticket ->
                System.out.println(ticket.getIssue() + " raised by " + ticket.getUser().getUsername())
        );

        // Only print tickets if user1 actually has some
        userRepository.findById(user1.getId()).ifPresent(u -> {
            if (u.getTickets() != null) {
                u.getTickets().forEach(ticket ->
                        System.out.println(u.getUsername() + " has ticket: " + ticket.getIssue())
                );
            }
        });
    }
}




