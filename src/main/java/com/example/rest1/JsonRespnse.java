package com.example.rest1;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.HashMap;
import java.util.Map;

@Path("/json")
public class JsonRespnse {

    @GET
    @Produces(MediaType.APPLICATION_JSON)



    public Map<String,String> getJson()
    {
        Map<String,String> response = new HashMap<>();
        response.put("message","this is json type");
        response.put("status", "this is success ");
        return response;
    }
}
