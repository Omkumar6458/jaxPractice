package com.example.rest1;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/Query")
public class QueryParamExample {
    @GET
    @Produces(MediaType.TEXT_PLAIN)

    public String getQuery(@QueryParam("id") int id, @QueryParam("password") String password) {

        return "id=" + id + ", password=" + password;

    }
}
