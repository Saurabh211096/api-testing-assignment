package com.api.assignment.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    
    private static Properties properties;
    private static final String CONFIG_FILE = "src/test/resources/config/config.properties";
    
    static {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE);
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            System.out.println("Config file not found, using default values");
        }
    }
    
    public static String getPetStoreBaseUrl() {
        return properties.getProperty("petstore.base.url", "https://petstore.swagger.io/v2");
    }
    
    public static String getRestfulApiBaseUrl() {
        return properties.getProperty("restful.base.url", "https://api.restful-api.dev");
    }
}