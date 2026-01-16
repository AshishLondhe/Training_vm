package com.cencora.ticket_service.repository;

import com.cencora.ticket_service.model.Ticket;
import com.cencora.ticket_service.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    List<Ticket> findByStatus(Status status);
//    @Query("select t from Ticket t where t.raisedBy = :userId")
//    List<Ticket> findByRaisedBy(@Param("userId") Integer userId);
}
