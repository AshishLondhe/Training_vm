package com.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;
import java.util.Map;

@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @POST
    @Path("/signup")
    public Response signup(Map<String, String> data) {
        System.out.println("Signup called with data: " + data);
        String name = data.get("name");
        String email = data.get("email");
        String password = data.get("password");

        if (User.findByEmail(email) != null) {
            System.out.println("User already exists: " + email);
            return Response.status(Response.Status.BAD_REQUEST).entity(Map.of("error", "User already exists")).build();
        }

        User user = new User();
        user.name = name;
        user.email = email;
        user.password = BCrypt.hashpw(password, BCrypt.gensalt());
        user.persist();
        System.out.println("User created: " + user.email + " with ID: " + user.id);

        String token = "token-" + user.id;

        return Response.ok(Map.of("token", token)).build();
    }

    @POST
    @Path("/login")
    public Response login(Map<String, String> data) {
        System.out.println("Login called with data: " + data);
        String email = data.get("email");
        String password = data.get("password");

        User user = User.findByEmail(email);
        if (user == null || !BCrypt.checkpw(password, user.password)) {
            System.out.println("Invalid credentials for: " + email);
            return Response.status(Response.Status.UNAUTHORIZED).entity(Map.of("error", "Invalid credentials")).build();
        }

        String token = "token-" + user.id;
        System.out.println("Login successful for: " + email);

        return Response.ok(Map.of("token", token)).build();
    }

    @GET
    @Path("/user")
    public Response getUser(@HeaderParam("Authorization") String authHeader) {
        System.out.println("Get user called with header: " + authHeader);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("Unauthorized: missing or invalid header");
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        String token = authHeader.substring(7);
        if (!token.startsWith("token-")) {
            System.out.println("Unauthorized: invalid token format");
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        try {
            Long userId = Long.parseLong(token.substring(6));
            User user = User.findById(userId);
            if (user == null) {
                System.out.println("User not found for ID: " + userId);
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            System.out.println("User data retrieved for: " + user.email);
            return Response.ok(Map.of("name", user.name, "email", user.email)).build();
        } catch (Exception e) {
            System.out.println("Error parsing token: " + e.getMessage());
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    @GET
    @Path("/users")
    public Response getAllUsers() {
        List<User> users = User.listAll();
        return Response.ok(users).build();
    }
}
