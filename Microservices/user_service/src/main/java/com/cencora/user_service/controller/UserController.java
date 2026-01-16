package com.cencora.user_service.controller;

import com.cencora.user_service.client.TicketServiceClient;
import com.cencora.user_service.model.TicketDTO;
import com.cencora.user_service.model.User;
import com.cencora.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("by-id/{id}")
    public User getUser(@PathVariable Integer id) {
        return userService.getUserById(id);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Integer id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }

    @Autowired
    private TicketServiceClient ticketServiceClient;

    @GetMapping("/ticketdto/{userId}")
    public List<TicketDTO> getTickets(@PathVariable Integer userId) {
        return Arrays.asList(ticketServiceClient.getTicketRaisedByUser(userId));
    }

}
