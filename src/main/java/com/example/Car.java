package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle {
    private final Engine engine;

    // Constructor Injection (Recommended approach)
    @Autowired
    public Car(@Qualifier("petrolEngine") Engine engine) {
        this.engine = engine;
        System.out.println("Car created with " + engine.getType() + " via Constructor Injection");
    }

    @Override
    public void drive() {
        engine.start();
        System.out.println("Driving a Car 🚗");
        engine.stop();
    }
}
