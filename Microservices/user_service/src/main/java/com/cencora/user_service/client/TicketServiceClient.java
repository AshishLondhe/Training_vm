package com.cencora.user_service.client;

import com.cencora.user_service.model.TicketDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TicketServiceClient {
    @Autowired
    private RestTemplate restTemplate;

    public TicketDTO getTicketRaisedByUser(Integer userId) {
        return restTemplate.getForObject("http://ticket-service/api/tickets/by-id/" + userId, TicketDTO.class);
    }
}
