package com.example.controller;

import com.example.service.NotificationManager;
import com.example.config.DatabaseConfig.DatabaseHealthCheck;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Demo controller to showcase all annotations in action
 */
@RestController
@RequestMapping("/api/demo")
public class DemoController {
    
    private final NotificationManager notificationManager;
    private final DatabaseHealthCheck healthCheck;
    
    @Autowired
    public DemoController(NotificationManager notificationManager, 
                         DatabaseHealthCheck healthCheck) {
        this.notificationManager = notificationManager;
        this.healthCheck = healthCheck;
    }
    
    /**
     * GET /api/demo
     * Demonstrates all the annotations working together
     */
    @GetMapping
    public Map<String, Object> demonstrateAnnotations() {
        Map<String, Object> response = new HashMap<>();
        
        response.put("message", "Spring Boot Annotations Demo");
        response.put("description", "This endpoint demonstrates all major Spring annotations");
        
        // Test @Configuration and @Bean
        response.put("databaseConnected", healthCheck.checkHealth());
        healthCheck.displayStatus();
        
        // Test @Value annotation
        notificationManager.displayConfiguration();
        
        // Test @Qualifier with @Autowired
        notificationManager.sendBoth("Hello from Spring Boot!");
        
        response.put("annotations_demonstrated", new String[]{
            "@SpringBootApplication",
            "@Component", 
            "@Service",
            "@Repository",
            "@Controller",
            "@RestController",
            "@Autowired",
            "@Qualifier",
            "@Value",
            "@Configuration",
            "@Bean"
        });
        
        return response;
    }
    
    @GetMapping("/health")
    public Map<String, Object> checkHealth() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", healthCheck.checkHealth() ? "UP" : "DOWN");
        response.put("message", "Database health check");
        healthCheck.displayStatus();
        return response;
    }
    
    @GetMapping("/notify")
    public Map<String, String> sendNotification() {
        notificationManager.sendBoth("Test notification from demo endpoint");
        return Map.of("status", "Notifications sent", "message", "Check console logs");
    }
}
