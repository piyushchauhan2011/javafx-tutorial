package com.example.javafxtutorial;

public class GreetingService {
    public String formatGreeting(String rawName) {
        String name = rawName == null ? "" : rawName.trim();
        if (name.isEmpty()) {
            return "Hello, stranger!";
        }
        return "Hello, " + name + "!";
    }
}
