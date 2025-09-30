package com.example.component;

import org.springframework.stereotype.Component;

/**
 * @Component - Generic Spring-managed component
 * 
 * What it does:
 * - Marks the class as a Spring bean (component)
 * - Spring creates and manages the lifecycle of this object
 * - Can be injected into other beans using @Autowired
 * - Base annotation for @Service, @Repository, and @Controller
 * 
 * When to use @Component:
 * - For general-purpose Spring beans
 * - When the class doesn't fit into Service/Repository/Controller categories
 * - For utility classes, helpers, or any class you want Spring to manage
 */
@Component
public class EmailService {
    
    public void sendEmail(String to, String subject, String body) {
        // Simulate sending email
        System.out.println("===========================================");
        System.out.println("Sending Email:");
        System.out.println("To: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println("===========================================");
    }
    
    public void sendWelcomeEmail(String userEmail, String userName) {
        sendEmail(
            userEmail,
            "Welcome to Our Service!",
            "Hello " + userName + ", thank you for joining us!"
        );
    }
}
