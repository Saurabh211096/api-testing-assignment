package com.api.assignment.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LaptopData {
    
    private int year;
    private double price;
    
    @JsonProperty("CPU model")
    private String CPU_model;
    
    @JsonProperty("Hard disk size")
    private String Hard_disk_size;
    
    // Default constructor
    public LaptopData() {
    }
    
    // Constructor with all fields
    public LaptopData(int year, double price, String CPU_model, String Hard_disk_size) {
        this.year = year;
        this.price = price;
        this.CPU_model = CPU_model;
        this.Hard_disk_size = Hard_disk_size;
    }
    
    // Getters and Setters
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getCPU_model() {
        return CPU_model;
    }
    
    public void setCPU_model(String CPU_model) {
        this.CPU_model = CPU_model;
    }
    
    public String getHard_disk_size() {
        return Hard_disk_size;
    }
    
    public void setHard_disk_size(String Hard_disk_size) {
        this.Hard_disk_size = Hard_disk_size;
    }
}