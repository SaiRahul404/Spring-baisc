package com.example.repository;

import com.example.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @Repository - Marks this interface as a Data Access Object (DAO)
 * 
 * What it does:
 * - Indicates that this class/interface is responsible for database operations
 * - Automatically translates database exceptions into Spring's DataAccessException
 * - Makes the class a Spring-managed bean (component)
 * - Spring Data JPA automatically provides implementation at runtime
 * 
 * Key Benefits:
 * - Exception translation for database errors
 * - Automatic CRUD operations without writing code
 * - Type-safe queries
 * 
 * Note: With Spring Data JPA, you don't need to explicitly add @Repository
 * because JpaRepository already marks it as a repository component.
 * But it's good practice to add it for clarity.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring Data JPA automatically provides implementations for:
    // - save(User user)
    // - findById(Long id)
    // - findAll()
    // - deleteById(Long id)
    // - count()
    // etc.
    
    // Custom query methods - Spring generates implementation based on method name
    User findByEmail(String email);
    
    // You can also define custom queries using @Query annotation
    // @Query("SELECT u FROM User u WHERE u.name = ?1")
    // User findByCustomName(String name);
}
