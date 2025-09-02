//package com.example.rest1;
//
//
//import jakarta.ws.rs.Consumes;
//import jakarta.ws.rs.POST;
//import jakarta.ws.rs.Path;
//import jakarta.ws.rs.Produces;
//import jakarta.ws.rs.core.MediaType;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Path("/reg")
//public class PostExample {
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public Map<String, Object> createUser(Map<String, Object> userData) {
//        // Example: just echo back with extra info
//        Map<String, Object> response = new HashMap<>();
//        response.put("message", "User created successfully!");
//        response.put("user", userData);
//        response.put("status", "success");
//        return response;
//    }
//
//}
