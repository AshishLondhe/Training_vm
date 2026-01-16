package org.cencora;



import org.cencora.TicketRaised;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TicketRaisedRepository implements PanacheRepository<TicketRaised> {
}

