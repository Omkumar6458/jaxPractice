package com.example.rest1;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

 @Path("/user")
public class PathParam1 {
    @GET
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)

    public String getuser(@PathParam("id") int id )
    {
        return "user id "+  id;
    }


}
