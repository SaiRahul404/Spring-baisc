# Complete Guide to Spring Boot Annotations

This guide explains all major Spring Boot annotations with practical code examples from this project.

---

## Table of Contents
1. [@SpringBootApplication](#springbootapplication)
2. [@Component](#component)
3. [@Service](#service)
4. [@Repository](#repository)
5. [@Controller](#controller)
6. [@RestController](#restcontroller)
7. [@Autowired](#autowired)
8. [@Qualifier](#qualifier)
9. [@Value](#value)
10. [@Configuration](#configuration)
11. [@Bean](#bean)

---

## @SpringBootApplication

**Location:** `src/main/java/com/example/SpringAnnotationsDemoApp.java`

### What it does:
- **Main entry point** for Spring Boot applications
- Combines three annotations in one:
  - `@Configuration` - Marks class as a source of bean definitions
  - `@EnableAutoConfiguration` - Enables Spring Boot's auto-configuration
  - `@ComponentScan` - Scans for components in current package and sub-packages

### Code Example:
```java
@SpringBootApplication
public class SpringAnnotationsDemoApp {
    public static void main(String[] args) {
        SpringApplication.run(SpringAnnotationsDemoApp.class, args);
    }
}
```

### Key Points:
- Place this on your **main class** only
- Automatically scans all packages under the main class package
- Sets up embedded server (Tomcat by default)
- Enables auto-configuration based on classpath dependencies

---

## @Component

**Location:** `src/main/java/com/example/component/EmailService.java`

### What it does:
- Marks a class as a **Spring-managed component**
- Spring creates and manages the lifecycle of this bean
- Can be injected into other beans using `@Autowired`
- **Base annotation** for `@Service`, `@Repository`, and `@Controller`

### Code Example:
```java
@Component
public class EmailService {
    
    public void sendEmail(String to, String subject, String body) {
        System.out.println("Sending Email:");
        System.out.println("To: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
    }
    
    public void sendWelcomeEmail(String userEmail, String userName) {
        sendEmail(userEmail, "Welcome!", "Hello " + userName);
    }
}
```

### When to use:
- General-purpose Spring beans
- Utility classes or helpers
- Classes that don't fit into Service/Repository/Controller categories

---

## @Service

**Location:** `src/main/java/com/example/service/UserService.java`

### What it does:
- Marks a class as a **Service Layer** component
- Indicates that the class contains **business logic**
- Specialization of `@Component`
- Makes the class a Spring-managed bean

### Code Example:
```java
@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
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
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
```

### Service Layer Responsibilities:
- Business logic implementation
- Transaction management
- Coordination between controllers and repositories
- Data transformation and validation

### @Service vs @Component:
- `@Service` has semantic meaning (business logic layer)
- Both work the same technically
- `@Service` improves code readability and organization

---

## @Repository

**Location:** `src/main/java/com/example/repository/UserRepository.java`

### What it does:
- Marks interface/class as a **Data Access Object (DAO)**
- Indicates responsibility for database operations
- Automatically translates database exceptions into Spring's `DataAccessException`
- Specialization of `@Component`

### Code Example:
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring Data JPA automatically provides implementations for:
    // - save(User user)
    // - findById(Long id)
    // - findAll()
    // - deleteById(Long id)
    // - count()
    
    // Custom query methods - Spring generates implementation based on method name
    User findByEmail(String email);
}
```

### Key Benefits:
- Exception translation for database errors
- Automatic CRUD operations without writing code (with Spring Data JPA)
- Type-safe queries
- Clear separation of data access layer

### Note:
With Spring Data JPA, `@Repository` is optional on interfaces extending `JpaRepository` because `JpaRepository` already marks it as a repository component. However, it's good practice to add it for clarity.

---

## @Controller

**Location:** `src/main/java/com/example/controller/UserViewController.java`

### What it does:
- Marks class as a **Spring MVC Controller**
- Handles HTTP requests and returns **views** (HTML pages)
- Used for traditional web applications with server-side rendering
- Methods return **view names** or `ModelAndView` objects

### Code Example:
```java
@Controller
@RequestMapping("/users")
public class UserViewController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("title", "User List");
        return "user-list"; // Returns VIEW NAME (e.g., user-list.html)
    }
    
    @GetMapping("/{id}")
    public String viewUser(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "user-details"; // Returns VIEW NAME
    }
}
```

### When to use:
- Traditional web applications with HTML pages
- Server-side rendering with template engines (Thymeleaf, JSP, etc.)
- When you need to return views, not data

---

## @RestController

**Location:** `src/main/java/com/example/controller/UserRestController.java`

### What it does:
- Specialized controller for **RESTful web services**
- Combines `@Controller` + `@ResponseBody`
- Automatically serializes return values to **JSON/XML**
- All methods return **data directly**, not views

### Code Example:
```java
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    
    private final UserService userService;
    private final EmailService emailService;
    
    @Autowired
    public UserRestController(UserService userService, EmailService emailService) {
        this.userService = userService;
        this.emailService = emailService;
    }
    
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers(); // Returns JSON array
    }
    
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id); // Returns JSON object
    }
    
    @PostMapping
    public User createUser(@RequestParam String name, @RequestParam String email) {
        User user = userService.createUser(name, email);
        emailService.sendWelcomeEmail(user.getEmail(), user.getName());
        return user; // Returns JSON object
    }
    
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}
```

### @RestController vs @Controller:

| Aspect | @Controller | @RestController |
|--------|------------|----------------|
| Purpose | Web pages (MVC) | REST APIs |
| Returns | View names | Data (JSON/XML) |
| Response Body | Needs `@ResponseBody` | Automatic |
| Content-Type | text/html | application/json |
| Use Case | Traditional web apps | SPAs, Mobile backends |

### When to use:
- Building REST APIs
- Single Page Applications (SPA) backends
- Mobile app backends
- Microservices

---

## @Autowired

**Locations:**
- Field injection: `src/main/java/com/example/service/UserService.java`
- Constructor injection: `src/main/java/com/example/controller/UserRestController.java`

### What it does:
- Tells Spring to **automatically inject dependencies**
- No need to manually create objects with `new` keyword
- Supports three types of injection:
  1. **Field injection** (not recommended)
  2. **Constructor injection** (BEST PRACTICE)
  3. **Setter injection**

### Code Examples:

#### 1. Field Injection (Simple but not recommended):
```java
@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User createUser(String name, String email) {
        return userRepository.save(new User(name, email));
    }
}
```

#### 2. Constructor Injection (BEST PRACTICE):
```java
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    
    private final UserService userService;
    private final EmailService emailService;
    
    @Autowired // Optional since Spring 4.3 for single constructor
    public UserRestController(UserService userService, EmailService emailService) {
        this.userService = userService;
        this.emailService = emailService;
    }
}
```

### Why Constructor Injection is Best:
- ✅ **Immutability** - Fields can be `final`
- ✅ **Easier testing** - Can pass mock objects in constructor
- ✅ **Makes dependencies explicit** - Clear what's required
- ✅ **No reflection needed** - Better performance
- ✅ **Prevents null pointer exceptions**

---

## @Qualifier

**Location:** `src/main/java/com/example/service/NotificationManager.java`

### What it does:
- Specifies **which bean to inject** when multiple candidates exist
- Resolves ambiguity when multiple beans of the same type are available
- Used together with `@Autowired`

### The Problem:
```java
// Two implementations of the same interface
@Component
public class SmsNotificationService implements NotificationService { }

@Component
public class PushNotificationService implements NotificationService { }

// Without @Qualifier, Spring doesn't know which one to inject!
@Autowired
private NotificationService service; // ❌ ERROR: Multiple beans found
```

### The Solution:
```java
@Service
public class NotificationManager {
    
    @Autowired
    @Qualifier("smsNotificationService")  // Bean name (camelCase class name)
    private NotificationService smsService;
    
    @Autowired
    @Qualifier("pushNotificationService")
    private NotificationService pushService;
    
    public void sendViaSms(String message) {
        smsService.sendNotification(message);
    }
    
    public void sendViaPush(String message) {
        pushService.sendNotification(message);
    }
}
```

### Key Points:
- Bean names are **camelCase** versions of class names by default
- `SmsNotificationService` → bean name: `"smsNotificationService"`
- You can specify custom bean names: `@Component("customName")`

---

## @Value

**Location:** `src/main/java/com/example/service/NotificationManager.java`

### What it does:
- Injects values from **application.properties** or environment variables
- Supports default values using `:`
- Can inject primitives, Strings, and complex objects

### application.properties:
```properties
app.name=Spring Annotations Demo
app.version=2.0.0
notification.enabled=true
max.notifications=100
```

### Code Example:
```java
@Service
public class NotificationManager {
    
    @Value("${app.name:Spring Boot Demo}")
    private String appName;
    
    @Value("${app.version:1.0}")
    private String appVersion;
    
    @Value("${notification.enabled:true}")
    private boolean notificationEnabled;
    
    @Value("${max.notifications:100}")
    private int maxNotifications;
    
    public void displayConfiguration() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + appVersion);
        System.out.println("Notifications Enabled: " + notificationEnabled);
        System.out.println("Max Notifications: " + maxNotifications);
    }
}
```

### Common Usage Patterns:

| Pattern | Example | Description |
|---------|---------|-------------|
| Property file | `@Value("${property.name}")` | From application.properties |
| With default | `@Value("${property:default}")` | Default if property missing |
| System property | `@Value("#{systemProperties['key']}")` | Java system properties |
| Environment var | `@Value("${ENV_VAR}")` | Environment variables |

---

## @Configuration

**Location:** `src/main/java/com/example/config/DatabaseConfig.java`

### What it does:
- Marks class as a **source of bean definitions**
- Contains methods annotated with `@Bean`
- Replaces XML configuration files
- Spring processes this class and registers beans in IoC container

### Code Example:
```java
@Configuration
public class DatabaseConfig {
    
    @Value("${db.url:jdbc:h2:mem:testdb}")
    private String dbUrl;
    
    @Value("${db.username:sa}")
    private String dbUsername;
    
    @Bean
    public DatabaseConnection databaseConnection() {
        DatabaseConnection connection = new DatabaseConnection();
        connection.setUrl(dbUrl);
        connection.setUsername(dbUsername);
        connection.initialize();
        return connection;
    }
    
    @Bean
    public DatabaseHealthCheck healthCheck(DatabaseConnection connection) {
        return new DatabaseHealthCheck(connection);
    }
}
```

### When to use:
- Manual bean creation and configuration
- Third-party library beans you can't annotate
- Complex bean initialization logic
- Conditional bean creation

### @Configuration vs @Component:
- `@Configuration` is specialized for configuration purposes
- Methods with `@Bean` in `@Configuration` classes create Spring beans
- `@Configuration` uses CGLIB proxies to ensure singleton behavior
- `@Component` is for regular beans

---

## @Bean

**Location:** `src/main/java/com/example/config/DatabaseConfig.java`

### What it does:
- Tells Spring that this **method produces a bean**
- Method return value is registered in ApplicationContext
- Bean name is the **method name** by default
- Can specify custom name: `@Bean(name = "customName")`

### Code Examples:

#### Basic Bean:
```java
@Configuration
public class DatabaseConfig {
    
    @Bean
    public DatabaseConnection databaseConnection() {
        DatabaseConnection connection = new DatabaseConnection();
        connection.setUrl("jdbc:h2:mem:testdb");
        connection.initialize();
        return connection;
    }
}
```

#### Bean with Custom Name:
```java
@Bean(name = "prodDb")
public DatabaseConnection productionDatabase() {
    DatabaseConnection connection = new DatabaseConnection();
    connection.setUrl("jdbc:postgresql://prod:5432/db");
    return connection;
}
```

#### Bean with Dependencies:
```java
@Bean
public DatabaseHealthCheck healthCheck(DatabaseConnection databaseConnection) {
    // Spring automatically injects databaseConnection bean
    return new DatabaseHealthCheck(databaseConnection);
}
```

### When to use:
- Creating beans for **third-party classes** you can't modify
- Complex bean initialization requiring custom logic
- Beans needing constructor arguments or setup
- Conditional bean creation

### @Bean vs @Component:

| Aspect | @Bean | @Component |
|--------|-------|-----------|
| Where | In `@Configuration` class | On the class itself |
| How | Method returns the bean | Spring creates bean automatically |
| Use for | Third-party classes | Your own classes |
| Flexibility | High (custom logic) | Low (automatic) |

---

## Complete Example - All Annotations Together

### Demo Controller showing everything:
```java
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
    
    @GetMapping
    public Map<String, Object> demonstrateAnnotations() {
        Map<String, Object> response = new HashMap<>();
        
        // @Configuration and @Bean
        response.put("databaseConnected", healthCheck.checkHealth());
        
        // @Value
        notificationManager.displayConfiguration();
        
        // @Qualifier with @Autowired
        notificationManager.sendBoth("Hello from Spring Boot!");
        
        return response;
    }
}
```

---

## Project Structure

```
src/main/java/com/example/
├── SpringAnnotationsDemoApp.java      # @SpringBootApplication
├── models/
│   └── User.java                      # JPA Entity
├── repository/
│   └── UserRepository.java            # @Repository
├── service/
│   ├── UserService.java               # @Service, @Autowired
│   └── NotificationManager.java      # @Qualifier, @Value
├── component/
│   ├── EmailService.java              # @Component
│   ├── NotificationService.java      # Interface
│   ├── SmsNotificationService.java   # @Component
│   └── PushNotificationService.java  # @Component
├── controller/
│   ├── UserRestController.java       # @RestController
│   ├── UserViewController.java       # @Controller
│   └── DemoController.java           # Demo endpoint
└── config/
    └── DatabaseConfig.java            # @Configuration, @Bean

src/main/resources/
└── application.properties             # Configuration for @Value
```

---

## Quick Reference Table

| Annotation | Purpose | Layer | Example |
|-----------|---------|-------|---------|
| `@SpringBootApplication` | Main entry point | Application | Main class |
| `@Component` | General bean | Any | Utility classes |
| `@Service` | Business logic | Service | UserService |
| `@Repository` | Data access | Persistence | UserRepository |
| `@Controller` | Web MVC | Presentation | Returns views |
| `@RestController` | REST API | Presentation | Returns JSON |
| `@Autowired` | Dependency injection | Any | Inject dependencies |
| `@Qualifier` | Specify bean | Any | Multiple implementations |
| `@Value` | Property injection | Any | Configuration values |
| `@Configuration` | Bean definitions | Configuration | Config classes |
| `@Bean` | Manual bean creation | Configuration | Third-party beans |

---

## Running the Application

1. **Install dependencies:**
   ```bash
   mvn clean install
   ```

2. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

3. **Test the endpoints:**
   - Demo: http://localhost:8080/api/demo
   - Users API: http://localhost:8080/api/users
   - Health Check: http://localhost:8080/api/demo/health

4. **See annotations in action:**
   - Check console logs for bean creation
   - See notifications being sent
   - View database health checks
   - Observe configuration values from application.properties

---

## Key Takeaways

1. **@SpringBootApplication** - Use once on main class
2. **@Component, @Service, @Repository, @Controller** - Choose based on layer
3. **@RestController** - For REST APIs (returns JSON)
4. **@Autowired** - Constructor injection is best practice
5. **@Qualifier** - Disambiguate multiple beans
6. **@Value** - Inject properties from configuration
7. **@Configuration + @Bean** - Manual bean creation
8. **Layer separation** - Use appropriate annotations for each layer

---

## Best Practices

1. ✅ Use **constructor injection** over field injection
2. ✅ Use **meaningful bean names** with @Qualifier
3. ✅ Keep **configuration in application.properties**
4. ✅ Use **@RestController for APIs**, @Controller for views
5. ✅ **Separate layers** with appropriate annotations
6. ✅ Use **@Configuration for third-party beans**
7. ✅ Provide **default values** in @Value annotations
8. ✅ Keep **@Bean methods simple** and focused

---

## Additional Resources

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Framework Core](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)

---

**Happy Learning! 🚀**
