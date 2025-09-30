package com.example.controller;

import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Controller - Marks this class as a Spring MVC Controller
 * 
 * What it does:
 * - Handles HTTP requests and returns views (HTML pages)
 * - Used for traditional web applications with server-side rendering
 * - Methods typically return view names (String) or ModelAndView objects
 * - Works with template engines (Thymeleaf, JSP, FreeMarker, etc.)
 * 
 * Key Differences from @RestController:
 * - @Controller returns VIEW NAMES (e.g., "user-list.html")
 * - @RestController returns DATA (JSON/XML)
 * 
 * @Controller vs @RestController:
 * - @Controller = For web pages (MVC pattern)
 * - @RestController = For REST APIs (@Controller + @ResponseBody)
 * 
 * When to use @Controller:
 * - Traditional web applications with HTML pages
 * - Server-side rendering
 * - When you need to return views
 */
@Controller
@RequestMapping("/users")
public class UserViewController {
    
    private final UserService userService;
    
    @Autowired
    public UserViewController(UserService userService) {
        this.userService = userService;
    }
    
    /**
     * GET /users
     * Returns: view name "user-list" (would look for user-list.html template)
     * 
     * Model is used to pass data to the view
     */
    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("title", "User List");
        return "user-list"; // Returns view name, not data
    }
    
    /**
     * GET /users/{id}
     * Returns: view name for user details page
     */
    @GetMapping("/{id}")
    public String viewUser(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "user-details"; // Returns view name
    }
    
    /**
     * GET /users/create
     * Returns: form view for creating a user
     */
    @GetMapping("/create")
    public String createUserForm() {
        return "user-form"; // Returns view name
    }
}
