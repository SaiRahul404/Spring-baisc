package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Create IoC container (ApplicationContext)
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Get a bean (Spring creates it, not us!)
        Vehicle car = context.getBean(Car.class);
        car.drive();

        Vehicle bike = context.getBean(Bike.class);
        bike.drive();
    }
}
