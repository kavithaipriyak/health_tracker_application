package com.healthtracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HealthTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(HealthTrackerApplication.class, args);
        System.out.println("========================================");
        System.out.println("Health Tracker Application Started!");
        System.out.println("Access the application at: http://localhost:8080");
        System.out.println("========================================");
    }
}

