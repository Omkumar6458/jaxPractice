package com.example.rest1;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.awt.*;

@Path("/txt")
public class Hellotxt {
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String say()
    {
        return "text only ";
    }




}
