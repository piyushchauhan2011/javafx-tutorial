package com.example.javafxtutorial;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {
    private final GreetingService service = new GreetingService();

    @Test
    void formatsGreetingWithName() {
        assertEquals("Hello, Ada!", service.formatGreeting("Ada"));
    }

    @Test
    void trimsWhitespace() {
        assertEquals("Hello, Grace!", service.formatGreeting("  Grace  "));
    }

    @Test
    void handlesBlankInput() {
        assertEquals("Hello, stranger!", service.formatGreeting("   "));
        assertEquals("Hello, stranger!", service.formatGreeting(null));
    }
}
