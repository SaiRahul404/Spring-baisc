package com.example.controller;

import com.example.models.User;
import com.example.service.UserService;
import com.example.component.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @RestController - Specialized controller for RESTful web services
 * 
 * What it does:
 * - Combines @Controller and @ResponseBody
 * - Automatically serializes return values to JSON/XML
 * - Used for building REST APIs
 * - All methods return data directly (not views)
 * - Content-Type is typically application/json
 * 
 * When to use:
 * - Building REST APIs
 * - Returning JSON/XML data
 * - Single Page Applications (SPA) backends
 * - Mobile app backends
 * 
 * @RestController = @Controller + @ResponseBody on every method
 */
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    
    private final UserService userService;
    private final EmailService emailService;
    
    /**
     * Constructor-based injection (BEST PRACTICE)
     * 
     * Advantages over field injection:
     * - Immutability (fields can be final)
     * - Easier to test (can pass mocks in constructor)
     * - Makes dependencies explicit
     * - No reflection needed
     * 
     * @Autowired is optional on constructors (since Spring 4.3)
     */
    @Autowired
    public UserRestController(UserService userService, EmailService emailService) {
        this.userService = userService;
        this.emailService = emailService;
    }
    
    /**
     * GET /api/users
     * Returns: JSON array of all users
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    /**
     * GET /api/users/{id}
     * Returns: JSON object of specific user
     */
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    
    /**
     * POST /api/users
     * Accepts: JSON object with name and email
     * Returns: Created user as JSON
     */
    @PostMapping
    public User createUser(@RequestParam String name, @RequestParam String email) {
        User user = userService.createUser(name, email);
        // Send welcome email
        emailService.sendWelcomeEmail(user.getEmail(), user.getName());
        return user;
    }
    
    /**
     * PUT /api/users/{id}
     * Updates existing user
     */
    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String email) {
        return userService.updateUser(id, name, email);
    }
    
    /**
     * DELETE /api/users/{id}
     * Deletes a user
     */
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}
