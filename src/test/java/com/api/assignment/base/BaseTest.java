package com.api.assignment.base;

import com.api.assignment.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    
    protected static RequestSpecification requestSpec;
    protected static String petId;  // To store pet ID from TC_002 for later tests
    
    @BeforeClass
    public void setup() {
        // Default setup (will be overridden per test)
        System.out.println("BaseTest setup completed");
    }
    
    @BeforeMethod
    public void setRequestSpec() {
        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }
    
    // Helper to set PetStore base URL
    public void setPetStoreBaseUrl() {
        RestAssured.baseURI = ConfigReader.getPetStoreBaseUrl();
        System.out.println("Base URL set to PetStore: " + RestAssured.baseURI);
    }
    
    // Helper to set RESTful API base URL
    public void setRestfulApiBaseUrl() {
        RestAssured.baseURI = ConfigReader.getRestfulApiBaseUrl();
        System.out.println("Base URL set to RESTful API: " + RestAssured.baseURI);
    }
}