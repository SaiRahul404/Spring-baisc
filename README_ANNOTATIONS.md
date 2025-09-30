# Spring Boot Annotations - Complete Learning Guide

This project demonstrates **all major Spring Boot annotations** with practical, working code examples.

## 📚 What You'll Learn

All the essential Spring Boot annotations explained with real code:

1. **@SpringBootApplication** - Application entry point
2. **@Component** - Generic Spring bean
3. **@Service** - Business logic layer
4. **@Repository** - Data access layer
5. **@Controller** - Web MVC (returns views)
6. **@RestController** - REST API (returns JSON)
7. **@Autowired** - Dependency injection
8. **@Qualifier** - Specify which bean to inject
9. **@Value** - Inject configuration properties
10. **@Configuration** - Bean configuration class
11. **@Bean** - Manual bean creation

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Run the Application

```bash
# 1. Install dependencies
mvn clean install

# 2. Run the application
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

## 🎯 Test the Annotations

Once the application is running, visit these endpoints:

### 1. Main Demo Endpoint
```
http://localhost:8080/api/demo
```
This endpoint demonstrates ALL annotations working together:
- Shows database connection (@Configuration, @Bean)
- Displays configuration values (@Value)
- Sends notifications (@Qualifier, @Autowired)

### 2. Health Check
```
http://localhost:8080/api/demo/health
```
Tests the database health check bean

### 3. Notification Test
```
http://localhost:8080/api/demo/notify
```
Tests multiple bean implementations with @Qualifier

### 4. User API (REST API example)
```
GET    http://localhost:8080/api/users          - Get all users
POST   http://localhost:8080/api/users          - Create user
        ?name=John&email=john@example.com
GET    http://localhost:8080/api/users/1        - Get user by ID
DELETE http://localhost:8080/api/users/1        - Delete user
```

## 📖 Complete Documentation

For detailed explanations with code examples, see:
- **[SPRING_ANNOTATIONS_GUIDE.md](./SPRING_ANNOTATIONS_GUIDE.md)** - Complete guide with examples

## 📁 Project Structure

```
src/main/java/com/example/
├── SpringAnnotationsDemoApp.java      # @SpringBootApplication
│
├── models/
│   └── User.java                      # JPA Entity for database
│
├── repository/
│   └── UserRepository.java            # @Repository - Data access
│
├── service/
│   ├── UserService.java               # @Service - Business logic
│   └── NotificationManager.java      # @Qualifier, @Value demo
│
├── component/
│   ├── EmailService.java              # @Component
│   ├── SmsNotificationService.java   # @Component (SMS impl)
│   └── PushNotificationService.java  # @Component (Push impl)
│
├── controller/
│   ├── UserRestController.java       # @RestController - REST API
│   ├── UserViewController.java       # @Controller - Web views
│   └── DemoController.java           # Main demo endpoint
│
└── config/
    └── DatabaseConfig.java            # @Configuration, @Bean
```

## 🔍 What Each File Demonstrates

| File | Annotations | Purpose |
|------|-------------|---------|
| `SpringAnnotationsDemoApp.java` | @SpringBootApplication | Main application entry point |
| `UserService.java` | @Service, @Autowired | Business logic with dependency injection |
| `UserRepository.java` | @Repository | Database operations with Spring Data JPA |
| `EmailService.java` | @Component | Generic Spring bean |
| `UserRestController.java` | @RestController | REST API returning JSON |
| `UserViewController.java` | @Controller | MVC controller returning views |
| `NotificationManager.java` | @Qualifier, @Value | Multiple beans + configuration injection |
| `DatabaseConfig.java` | @Configuration, @Bean | Manual bean creation |

## 💡 Key Concepts Explained

### Dependency Injection Types

**Field Injection** (Simple but not recommended):
```java
@Autowired
private UserService userService;
```

**Constructor Injection** (BEST PRACTICE ✅):
```java
private final UserService userService;

@Autowired
public MyClass(UserService userService) {
    this.userService = userService;
}
```

### When to Use Each Annotation

- **@Component** → Generic utility classes
- **@Service** → Business logic layer
- **@Repository** → Database access layer
- **@Controller** → Web pages (returns HTML)
- **@RestController** → REST APIs (returns JSON)
- **@Configuration** → Bean configuration classes

### @Controller vs @RestController

```java
@Controller              // Returns view names (HTML pages)
public class WebController {
    @GetMapping("/page")
    public String showPage() {
        return "page";   // Returns "page.html"
    }
}

@RestController          // Returns data (JSON)
public class ApiController {
    @GetMapping("/api/data")
    public Data getData() {
        return data;     // Returns JSON
    }
}
```

## 🎓 Learning Path

1. **Start with the guide**: Read [SPRING_ANNOTATIONS_GUIDE.md](./SPRING_ANNOTATIONS_GUIDE.md)
2. **Run the app**: `mvn spring-boot:run`
3. **Test endpoints**: Visit http://localhost:8080/api/demo
4. **Read the code**: Explore each file to see annotations in action
5. **Check logs**: See how beans are created and injected

## 📊 Console Output

When you run the application, you'll see:

```
Creating DatabaseConnection bean...
Initializing database connection...
Creating DatabaseHealthCheck bean...

Spring Boot Application Started!
===========================================
Visit: http://localhost:8080/api/demo
Visit: http://localhost:8080/users
===========================================

CONFIGURATION VALUES (@Value):
App Name: Spring Annotations Demo
Version: 2.0.0
Notifications Enabled: true
Max Notifications: 100

📱 SMS Notification: Hello from Spring Boot!
🔔 Push Notification: Hello from Spring Boot!
```

## 🛠 Configuration

Edit `src/main/resources/application.properties` to change settings:

```properties
# Application Configuration
app.name=Spring Annotations Demo
app.version=2.0.0

# Notification Settings
notification.enabled=true
max.notifications=100

# Database Configuration
db.url=jdbc:h2:mem:testdb
db.username=sa
db.pool.size=20

# Server Configuration
server.port=8080
```

## 📌 Quick Reference

| Annotation | Purpose | Example Use Case |
|-----------|---------|------------------|
| @SpringBootApplication | Main entry point | Main application class |
| @Component | Generic bean | Utility classes |
| @Service | Business logic | UserService |
| @Repository | Data access | UserRepository |
| @Controller | Web pages | PageController |
| @RestController | REST API | UserRestController |
| @Autowired | Inject dependency | Constructor injection |
| @Qualifier | Select specific bean | Multiple implementations |
| @Value | Inject property | Configuration values |
| @Configuration | Bean config class | DatabaseConfig |
| @Bean | Create bean manually | Third-party objects |

## 🎯 Best Practices

1. ✅ Use **constructor injection** over field injection
2. ✅ Use **@RestController** for APIs, **@Controller** for web pages
3. ✅ Use **@Service** for business logic, **@Repository** for database
4. ✅ Use **@Configuration** + **@Bean** for third-party beans
5. ✅ Always provide **default values** in @Value: `@Value("${key:default}")`
6. ✅ Use **@Qualifier** when multiple beans of same type exist

## 📚 Additional Resources

- [Full Documentation](./SPRING_ANNOTATIONS_GUIDE.md)
- [Spring Boot Official Docs](https://docs.spring.io/spring-boot/)
- [Spring Framework Core](https://docs.spring.io/spring-framework/)

## 🤝 Contributing

This is an educational project. Feel free to explore and modify the code to enhance your learning!

## 📝 License

This project is for educational purposes.

---

**Happy Learning! 🚀**

For detailed explanations, code examples, and best practices, read the complete guide:
👉 **[SPRING_ANNOTATIONS_GUIDE.md](./SPRING_ANNOTATIONS_GUIDE.md)**
