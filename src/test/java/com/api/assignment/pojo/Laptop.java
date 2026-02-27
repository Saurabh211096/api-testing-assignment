package com.api.assignment.pojo;

public class Laptop {
    
    private String name;
    private LaptopData data;
    
    // Default constructor (required for Jackson)
    public Laptop() {
    }
    
    // Constructor with all fields
    public Laptop(String name, LaptopData data) {
        this.name = name;
        this.data = data;
    }
    
    // Getter and Setter for name
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    // Getter and Setter for data
    public LaptopData getData() {
        return data;
    }
    
    public void setData(LaptopData data) {
        this.data = data;
    }
}