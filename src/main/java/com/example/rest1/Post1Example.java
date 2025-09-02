package com.example.rest1;


import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

import java.awt.*;

@Path("/post")
public class Post1Example {

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)

    public String registerUser(@FormParam("username") String username,
                               @FormParam("email") String email) {
        return "Registered: " + username + " with " + email;
    }
}
