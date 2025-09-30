package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Bike implements Vehicle {
    private Engine engine;

    // Setter Injection
    @Autowired
    @Qualifier("electricEngine")
    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Bike configured with " + engine.getType() + " via Setter Injection");
    }

    @Override
    public void drive() {
        if (engine != null) {
            engine.start();
            System.out.println("Riding a Bike 🏍️");
            engine.stop();
        } else {
            System.out.println("No engine configured for Bike!");
        }
    }
}
