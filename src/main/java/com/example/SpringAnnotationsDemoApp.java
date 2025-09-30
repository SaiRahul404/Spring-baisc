package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication - The main annotation for Spring Boot applications
 * 
 * This annotation is a combination of three annotations:
 * 1. @Configuration - Marks the class as a source of bean definitions
 * 2. @EnableAutoConfiguration - Enables Spring Boot's auto-configuration mechanism
 * 3. @ComponentScan - Enables component scanning in the package and sub-packages
 * 
 * What it does:
 * - Starts the Spring Boot application
 * - Scans for components (@Component, @Service, @Repository, @Controller, etc.)
 * - Auto-configures beans based on classpath dependencies
 * - Sets up embedded server (Tomcat by default for web apps)
 */
@SpringBootApplication
public class SpringAnnotationsDemoApp {

    public static void main(String[] args) {
        // This launches the Spring Boot application
        // It creates the ApplicationContext and starts the embedded server
        SpringApplication.run(SpringAnnotationsDemoApp.class, args);
        
        System.out.println("\n===========================================");
        System.out.println("Spring Boot Application Started!");
        System.out.println("===========================================");
        System.out.println("Visit: http://localhost:8080/api/demo");
        System.out.println("Visit: http://localhost:8080/users");
        System.out.println("===========================================\n");
    }
}
