package com.cencora.ticket_service.client;

import com.cencora.ticket_service.model.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserServiceClient {
    @Autowired
    private RestTemplate restTemplate;

    public UserDTO getUserById(Integer userId) {
        return restTemplate.getForObject("http://user-service/api/users/by-id/" + userId, UserDTO.class);
    }
}
