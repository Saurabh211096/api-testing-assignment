package com.api.assignment.utils;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class RestfulAPI {
    
    // TC_006: Create object using HashMap (we'll overload for POJO too)
    public static Response createObjectWithHashMap(String name, int year, double price, 
            String cpuModel, String hardDiskSize) {
        
        // Build nested data map as JSON string
        String dataJson = String.format(
            "{" +
            "\"year\":%d," +
            "\"price\":%.2f," +
            "\"CPU model\":\"%s\"," +
            "\"Hard disk size\":\"%s\"" +
            "}",
            year, price, cpuModel, hardDiskSize
        );
        
        String requestBody = String.format(
            "{" +
            "\"name\":\"%s\"," +
            "\"data\":%s" +
            "}",
            name, dataJson
        );
        
        return given()
                .contentType("application/json")
                .accept("application/json")
                .body(requestBody)
                .when()
                .post("/objects");
    }
    
    // Overloaded method for POJO (will be used with POJO class)
    public static Response createObjectWithPojo(Object pojoObject) {
        return given()
                .contentType("application/json")
                .accept("application/json")
                .body(pojoObject)
                .when()
                .post("/objects");
    }
}