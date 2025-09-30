package com.example;

import org.springframework.stereotype.Component;

@Component
public class PetrolEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Petrol Engine starting... Vroom! 🔥");
    }

    @Override
    public void stop() {
        System.out.println("Petrol Engine stopping...");
    }

    @Override
    public String getType() {
        return "Petrol Engine";
    }
}
