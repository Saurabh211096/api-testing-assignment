package com.api.assignment.tests;

import com.api.assignment.base.BaseTest;
import com.api.assignment.pojo.Laptop;
import com.api.assignment.pojo.LaptopData;
import com.api.assignment.utils.PetAPI;
import com.api.assignment.utils.RestfulAPI;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.*;

public class APITestAssignment extends BaseTest {
    
    private static long petId = 111;  // Using fixed ID as per PDF example
    
    // ==========================================
    // Q.1 - PET STORE API TESTS (5 Test Cases)
    // ==========================================
    
    // TC_001: Find pet by status
    @Test(priority = 1)
    public void TC_001_FindPetByStatus() {
        System.out.println("Executing TC_001: Find pet by status");
        
        setPetStoreBaseUrl();
        
        Response response = PetAPI.findPetByStatus("available");
        
        // Print response for debugging
        System.out.println("Response: " + response.asString().substring(0, Math.min(200, response.asString().length())) + "...");
        
        // Validate status code 200
        response.then()
                .statusCode(200)
                .body("$", not(empty()))  // Response should not be empty array
                .body("[0].status", equalTo("available"));  // First pet should have status "available"
        
        System.out.println("TC_001 PASSED: Found pets with status 'available'");
    }
    
    // TC_002: Add new pet to store
    @Test(priority = 2)
    public void TC_002_AddNewPet() {
        System.out.println("Executing TC_002: Add new pet to store");
        
        setPetStoreBaseUrl();
        
        Response response = PetAPI.addNewPet(petId, "doggie", "available");
        
        System.out.println("Response: " + response.asString());
        
        // Validate status code 200 (PetStore returns 200 for create, not 201)
        response.then()
                .statusCode(200)
                .body("id", equalTo((int)petId))  // ID should match what we sent
                .body("name", equalTo("doggie"))
                .body("status", equalTo("available"));
        
        System.out.println("TC_002 PASSED: Pet added with ID: " + petId);
    }
    
    // TC_003: Find pet by ID (same ID from TC_002)
    @Test(priority = 3, dependsOnMethods = "TC_002_AddNewPet")
    public void TC_003_FindPetById() {
        System.out.println("Executing TC_003: Find pet by ID");
        
        setPetStoreBaseUrl();
        
        Response response = PetAPI.findPetById(petId);
        
        System.out.println("Response: " + response.asString());
        
        // Validate status code 200
        response.then()
                .statusCode(200)
                .body("id", equalTo((int)petId))
                .body("name", equalTo("doggie"))
                .body("status", equalTo("available"));
        
        System.out.println("TC_003 PASSED: Found pet with ID: " + petId);
    }
    
    // TC_004: Update existing pet
    @Test(priority = 4, dependsOnMethods = "TC_003_FindPetById")
    public void TC_004_UpdatePet() {
        System.out.println("Executing TC_004: Update existing pet");
        
        setPetStoreBaseUrl();
        
        // Update pet name to "updated_doggie" and status to "sold"
        Response response = PetAPI.updatePet(petId, "updated_doggie", "sold");
        
        System.out.println("Response: " + response.asString());
        
        // Validate status code 200
        response.then()
                .statusCode(200)
                .body("id", equalTo((int)petId))
                .body("name", equalTo("updated_doggie"))
                .body("status", equalTo("sold"));
        
        System.out.println("TC_004 PASSED: Pet updated successfully");
    }
    
    // TC_005: Delete existing pet
    @Test(priority = 5, dependsOnMethods = "TC_004_UpdatePet")
    public void TC_005_DeletePet() {
        System.out.println("Executing TC_005: Delete existing pet");
        
        setPetStoreBaseUrl();
        
        Response response = PetAPI.deletePet(petId);
        
        System.out.println("Response: " + response.asString());
        
        // Validate status code 200
        response.then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo(String.valueOf(petId)));
        
        System.out.println("TC_005 PASSED: Pet deleted with ID: " + petId);
    }
    
    // ==========================================
    // Q.2 - RESTFUL API TEST (1 Test Case)
    // ==========================================
    
    // TC_006: Create object using HashMap and POJO
    @Test(priority = 6)
    public void TC_006_CreateObjectWithHashMapAndPojo() {
        System.out.println("Executing TC_006: Create object using HashMap and POJO");
        
        setRestfulApiBaseUrl();
        
        // PART 1: Using HashMap approach
        System.out.println("Part 1: Creating with HashMap...");
        
        Response hashMapResponse = RestfulAPI.createObjectWithHashMap(
            "Apple MacBook Pro 16",
            2019,
            1849.99,
            "Intel Core i9",
            "1 TB"
        );
        
        System.out.println("HashMap Response: " + hashMapResponse.asString());
        
        hashMapResponse.then()
                .statusCode(200)
                .body("name", equalTo("Apple MacBook Pro 16"))
                .body("data.year", equalTo(2019))
                .body("data.price", equalTo(1849.99f))
                .body("data.'CPU model'", equalTo("Intel Core i9"))
                .body("data.'Hard disk size'", equalTo("1 TB"))
                .body("id", notNullValue())
                .body("createdAt", notNullValue());
        
        System.out.println("HashMap approach PASSED");
        
        // PART 2: Using POJO approach (as required by PDF)
        System.out.println("Part 2: Creating with POJO...");
        
        // Create inner data object
        LaptopData laptopData = new LaptopData();
        laptopData.setYear(2019);
        laptopData.setPrice(1849.99);
        laptopData.setCPU_model("Intel Core i9");
        laptopData.setHard_disk_size("1 TB");
        
        // Create main laptop object
        Laptop laptop = new Laptop();
        laptop.setName("Apple MacBook Pro 16");
        laptop.setData(laptopData);
        
        // Send request with POJO
        Response pojoResponse = RestfulAPI.createObjectWithPojo(laptop);
        
        System.out.println("POJO Response: " + pojoResponse.asString());
        
        // FIX: Use correct JSON path with spaces
        pojoResponse.then()
                .statusCode(200)
                .body("name", equalTo("Apple MacBook Pro 16"))
                .body("data.year", equalTo(2019))
                .body("data.price", equalTo(1849.99f))
                .body("data.'CPU model'", equalTo("Intel Core i9"))        // CHANGED
                .body("data.'Hard disk size'", equalTo("1 TB"))            // CHANGED
                .body("id", notNullValue())
                .body("createdAt", notNullValue());
        
        System.out.println("TC_006 PASSED: Object created with both HashMap and POJO");
    }
}