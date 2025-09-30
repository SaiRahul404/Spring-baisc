package com.example;

import org.springframework.stereotype.Component;

@Component
public class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Electric Engine starting... Silent! ⚡");
    }

    @Override
    public void stop() {
        System.out.println("Electric Engine stopping silently...");
    }

    @Override
    public String getType() {
        return "Electric Engine";
    }
}
