package com.example;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("api/users")
public class UserResource {

    @Inject
    UserService userService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<User> getUsers() {
        return userService.getActiveUsers();
    }

    @GET
    @Path("/test")
    @Produces(MediaType.APPLICATION_JSON)
    public List<User1> getUsers1() {
        return userService.getDummyUsers();
    }

    @POST
    @Path("/post/test")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response postUsers(User user) {
        System.out.println(user);
        return null;
    }

    @GET
    @Path("/init")
    @Transactional
    public String init() {
        User alice = new User();
        alice.name = "Alice";
        alice.email = "alice@quark.us";
        userService.insertUser(alice);
        return "Created Alice";
    }
}
