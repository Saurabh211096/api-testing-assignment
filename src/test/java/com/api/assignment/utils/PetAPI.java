package com.api.assignment.utils;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class PetAPI {
    
    // TC_001: Find pet by status
    public static Response findPetByStatus(String status) {
        return given()
                .accept("application/json")
                .queryParam("status", status)
                .when()
                .get("/pet/findByStatus");
    }
    
    // TC_002: Add new pet to store
    public static Response addNewPet(long id, String name, String status) {
        String requestBody = String.format(
            "{" +
            "\"id\":%d," +
            "\"category\":{\"id\":0,\"name\":\"string\"}," +
            "\"name\":\"%s\"," +
            "\"photoUrls\":[\"http://example.com/photo.jpg\"]," +
            "\"tags\":[{\"id\":0,\"name\":\"string\"}]," +
            "\"status\":\"%s\"" +
            "}",
            id, name, status
        );
        
        return given()
                .contentType("application/json")
                .accept("application/json")
                .body(requestBody)
                .when()
                .post("/pet");
    }
    
    // TC_003: Find pet by ID
    public static Response findPetById(long petId) {
        return given()
                .accept("application/json")
                .when()
                .get("/pet/" + petId);
    }
    
    // TC_004: Update existing pet
    public static Response updatePet(long id, String name, String status) {
        String requestBody = String.format(
            "{" +
            "\"id\":%d," +
            "\"category\":{\"id\":0,\"name\":\"string\"}," +
            "\"name\":\"%s\"," +
            "\"photoUrls\":[\"string\"]," +
            "\"tags\":[{\"id\":0,\"name\":\"string\"}]," +
            "\"status\":\"%s\"" +
            "}",
            id, name, status
        );
        
        return given()
                .contentType("application/json")
                .accept("application/json")
                .body(requestBody)
                .when()
                .put("/pet");
    }
    
    // TC_005: Delete pet
    public static Response deletePet(long petId) {
        return given()
                .accept("application/json")
                .when()
                .delete("/pet/" + petId);
    }
}