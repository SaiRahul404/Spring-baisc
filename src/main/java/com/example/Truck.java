package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Truck implements Vehicle {
    // Field Injection (Less recommended but commonly used)
    @Autowired
    @Qualifier("petrolEngine")
    private Engine engine;

    // Spring will inject the dependency directly into the field
    // No constructor or setter needed for DI

    @Override
    public void drive() {
        System.out.println("Truck configured with " + engine.getType() + " via Field Injection");
        engine.start();
        System.out.println("Driving a heavy Truck 🚛");
        engine.stop();
    }
}
