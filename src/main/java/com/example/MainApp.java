package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Spring IoC and Dependency Injection Demo ===\n");

        // Create IoC container (ApplicationContext)
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("\n1. Constructor Injection Example:");
        System.out.println("----------------------------------");
        // Spring injects PetrolEngine into Car via constructor
        Vehicle car = context.getBean(Car.class);
        car.drive();

        System.out.println("\n2. Setter Injection Example:");
        System.out.println("-----------------------------");
        // Spring injects ElectricEngine into Bike via setter
        Vehicle bike = context.getBean(Bike.class);
        bike.drive();

        System.out.println("\n3. Field Injection Example:");
        System.out.println("----------------------------");
        // Spring injects PetrolEngine into Truck via field
        Vehicle truck = context.getBean(Truck.class);
        truck.drive();

        System.out.println("\n4. Demonstrating Dependency Injection Benefits:");
        System.out.println("-----------------------------------------------");
        System.out.println("✅ Objects are loosely coupled");
        System.out.println("✅ Dependencies are managed by Spring");
        System.out.println("✅ Easy to test and change implementations");
        System.out.println("✅ No need to manually create Engine objects");

        // Show that we can get beans directly too
        System.out.println("\n5. Direct Bean Access:");
        System.out.println("----------------------");
        Engine petrolEngine = context.getBean("petrolEngine", Engine.class);
        Engine electricEngine = context.getBean("electricEngine", Engine.class);
        
        System.out.println("Available engines in container:");
        System.out.println("- " + petrolEngine.getType());
        System.out.println("- " + electricEngine.getType());
    }
}
