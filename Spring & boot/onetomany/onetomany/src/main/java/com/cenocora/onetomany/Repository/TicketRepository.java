package com.cenocora.onetomany.Repository;

import com.cenocora.onetomany.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {
}