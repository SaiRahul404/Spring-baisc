package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

/**
 * @Configuration - Marks this class as a source of bean definitions
 * 
 * What it does:
 * - Indicates that this class contains @Bean methods
 * - Spring will process this class and register beans in the IoC container
 * - Replaces XML configuration files
 * - Can be used with @ComponentScan, @Import, and other configuration annotations
 * 
 * @Configuration vs @Component:
 * - @Configuration is specialized for configuration purposes
 * - Methods annotated with @Bean in @Configuration classes return Spring beans
 * - @Configuration uses CGLIB proxies to ensure singleton behavior
 * 
 * When to use:
 * - When you need to manually create and configure beans
 * - For third-party library beans that you can't annotate
 * - For complex bean initialization logic
 * - For conditional bean creation
 */
@Configuration
public class DatabaseConfig {
    
    @Value("${db.url:jdbc:h2:mem:testdb}")
    private String dbUrl;
    
    @Value("${db.username:sa}")
    private String dbUsername;
    
    @Value("${db.pool.size:10}")
    private int poolSize;
    
    /**
     * @Bean - Tells Spring that this method produces a bean to be managed by Spring
     * 
     * What it does:
     * - The method return value is registered as a bean in the ApplicationContext
     * - Bean name is the method name (by default)
     * - Can specify custom name: @Bean(name = "customName")
     * - Spring will call this method and manage the returned object
     * 
     * When to use:
     * - Creating beans for third-party classes you can't modify
     * - Complex bean initialization that requires custom logic
     * - Beans that need constructor arguments or setup
     * - Conditional bean creation
     * 
     * @Bean vs @Component:
     * - @Bean: Used in @Configuration classes, method returns the bean
     * - @Component: Used on classes, Spring creates the bean automatically
     */
    @Bean
    public DatabaseConnection databaseConnection() {
        System.out.println("Creating DatabaseConnection bean...");
        DatabaseConnection connection = new DatabaseConnection();
        connection.setUrl(dbUrl);
        connection.setUsername(dbUsername);
        connection.setPoolSize(poolSize);
        connection.initialize();
        return connection;
    }
    
    /**
     * Bean with custom name
     * Bean name: "prodDb" instead of method name
     */
    @Bean(name = "prodDb")
    public DatabaseConnection productionDatabase() {
        System.out.println("Creating Production DatabaseConnection bean...");
        DatabaseConnection connection = new DatabaseConnection();
        connection.setUrl("jdbc:postgresql://prod-server:5432/mydb");
        connection.setUsername("admin");
        connection.setPoolSize(50);
        connection.initialize();
        return connection;
    }
    
    /**
     * Bean that depends on another bean
     * Spring automatically injects the dependency
     */
    @Bean
    public DatabaseHealthCheck healthCheck(DatabaseConnection databaseConnection) {
        System.out.println("Creating DatabaseHealthCheck bean...");
        return new DatabaseHealthCheck(databaseConnection);
    }
    
    /**
     * Inner class representing a database connection
     * This could be a third-party library class that you can't annotate
     */
    public static class DatabaseConnection {
        private String url;
        private String username;
        private int poolSize;
        private boolean connected = false;
        
        public void initialize() {
            System.out.println("Initializing database connection...");
            System.out.println("URL: " + url);
            System.out.println("Username: " + username);
            System.out.println("Pool Size: " + poolSize);
            this.connected = true;
        }
        
        public boolean isConnected() {
            return connected;
        }
        
        public String getUrl() {
            return url;
        }
        
        public void setUrl(String url) {
            this.url = url;
        }
        
        public String getUsername() {
            return username;
        }
        
        public void setUsername(String username) {
            this.username = username;
        }
        
        public int getPoolSize() {
            return poolSize;
        }
        
        public void setPoolSize(int poolSize) {
            this.poolSize = poolSize;
        }
    }
    
    /**
     * Inner class for health checking
     */
    public static class DatabaseHealthCheck {
        private final DatabaseConnection connection;
        
        public DatabaseHealthCheck(DatabaseConnection connection) {
            this.connection = connection;
        }
        
        public boolean checkHealth() {
            return connection.isConnected();
        }
        
        public void displayStatus() {
            System.out.println("\n===========================================");
            System.out.println("DATABASE HEALTH CHECK:");
            System.out.println("===========================================");
            System.out.println("Connection Status: " + (checkHealth() ? "✓ Connected" : "✗ Disconnected"));
            System.out.println("Database URL: " + connection.getUrl());
            System.out.println("===========================================\n");
        }
    }
}
