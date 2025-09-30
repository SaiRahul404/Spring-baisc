# Spring IoC Demo

A simple demonstration project showcasing **Spring Framework's Inversion of Control (IoC)** container and **Dependency Injection** concepts.

## 📋 Project Overview

This project demonstrates the core concepts of Spring IoC through a simple vehicle example. It shows how Spring manages object creation and dependencies automatically, eliminating the need for manual object instantiation.

### Key Concepts Demonstrated

- **Inversion of Control (IoC)**: Spring container manages object lifecycle
- **Dependency Injection**: Automatic injection of dependencies
- **Component Scanning**: Auto-discovery of Spring components
- **Interface-based Programming**: Loose coupling through interfaces

## 🏗️ Project Structure

```
spring-ioc-demo/
├── pom.xml                           # Maven configuration
└── src/main/java/com/example/
    ├── Vehicle.java                  # Interface defining contract
    ├── Car.java                      # Concrete implementation (@Component)
    ├── Bike.java                     # Concrete implementation (@Component)
    ├── AppConfig.java                # Spring configuration (@Configuration)
    └── MainApp.java                  # Main application entry point
```

## 🛠️ Technologies Used

- **Java**: Programming language
- **Spring Framework 6.1.6**: IoC container and dependency injection
- **Maven**: Build and dependency management

## 📦 Dependencies

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-context</artifactId>
    <version>6.1.6</version>
</dependency>
```

## 🚀 Getting Started

### Prerequisites

- Java 8 or higher
- Maven 3.6 or higher

### Installation & Setup

1. **Clone or download the project**
   ```bash
   git clone <repository-url>
   cd spring-ioc-demo
   ```

2. **Compile the project**
   ```bash
   mvn compile
   ```

3. **Run the application**
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.MainApp"
   ```

   Or alternatively:
   ```bash
   java -cp target/classes:~/.m2/repository/org/springframework/spring-context/6.1.6/spring-context-6.1.6.jar:~/.m2/repository/org/springframework/spring-core/6.1.6/spring-core-6.1.6.jar:~/.m2/repository/org/springframework/spring-beans/6.1.6/spring-beans-6.1.6.jar:~/.m2/repository/org/springframework/spring-expression/6.1.6/spring-expression-6.1.6.jar:~/.m2/repository/org/springframework/spring-aop/6.1.6/spring-aop-6.1.6.jar:~/.m2/repository/org/springframework/spring-jcl/6.1.6/spring-jcl-6.1.6.jar com.example.MainApp
   ```

### Expected Output

```
Driving a Car 🚗
Riding a Bike 🏍️
```

## 💡 How It Works

### 1. Configuration Setup
```java
@Configuration
@ComponentScan(basePackages = "com.example")
public class AppConfig {
    // Tells Spring to scan for @Component classes
}
```

### 2. Component Definition
```java
@Component
public class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a Car 🚗");
    }
}
```

### 3. IoC Container Initialization
```java
ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
Vehicle car = context.getBean(Car.class);
car.drive();
```

## 🔍 Key Learning Points

1. **No Manual Object Creation**: Spring creates and manages objects automatically
2. **Component Scanning**: `@ComponentScan` finds all `@Component` annotated classes
3. **Loose Coupling**: Code depends on `Vehicle` interface, not concrete implementations
4. **Bean Management**: Spring IoC container handles object lifecycle
5. **Configuration**: `@Configuration` class defines how Spring should set up the context

## 🎯 Benefits Demonstrated

- **Reduced Boilerplate**: No need for `new Car()` or `new Bike()`
- **Easy Testing**: Can easily mock implementations
- **Flexible Architecture**: Easy to add new vehicle types
- **Centralized Configuration**: All Spring setup in one place

## 🔧 Extending the Project

To add a new vehicle type:

1. Create a new class implementing `Vehicle`
2. Annotate it with `@Component`
3. Spring will automatically discover and register it

Example:
```java
@Component
public class Truck implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a Truck 🚛");
    }
}
```

## 📚 Further Learning

This demo covers:
- Basic IoC container setup
- Component scanning
- Bean retrieval

Next steps to explore:
- Constructor injection
- Field injection
- Bean scopes (singleton, prototype)
- Autowiring
- Configuration properties

## 🤝 Contributing

Feel free to fork this project and experiment with additional Spring features!

## 📄 License

This project is for educational purposes and demonstrates basic Spring IoC concepts.
