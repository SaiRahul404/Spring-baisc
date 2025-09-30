package com.example.service;

import com.example.models.User;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Service - Marks this class as a Service Layer component
 * 
 * What it does:
 * - Indicates that this class contains business logic
 * - Makes the class a Spring-managed bean (component)
 * - Semantically indicates the service layer of the application
 * - Enables dependency injection
 * 
 * Service Layer Responsibilities:
 * - Business logic implementation
 * - Transaction management
 * - Coordination between controllers and repositories
 * - Data transformation and validation
 * 
 * @Service is a specialization of @Component
 */
@Service
public class UserService {
    
    /**
     * @Autowired - Tells Spring to automatically inject dependencies
     * 
     * What it does:
     * - Spring automatically finds and injects the required bean
     * - No need to manually create objects (new keyword)
     * - Supports field injection, constructor injection, and setter injection
     * 
     * Best Practice: Use constructor injection (shown in EmailService)
     */
    @Autowired
    private UserRepository userRepository;
    
    // Business logic methods
    
    public User createUser(String name, String email) {
        // Business logic: validate before saving
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        
        User user = new User(name, email);
        return userRepository.save(user);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
    
    public User updateUser(Long id, String name, String email) {
        User user = getUserById(id);
        user.setName(name);
        user.setEmail(email);
        return userRepository.save(user);
    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
