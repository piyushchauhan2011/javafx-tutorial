package com.example.javafxtutorial;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CounterModelTest {
    @Test
    void incrementsAndDecrements() {
        CounterModel model = new CounterModel();
        model.increment();
        model.increment();
        model.decrement();
        assertEquals(1, model.getValue());
    }

    @Test
    void neverGoesBelowZero() {
        CounterModel model = new CounterModel();
        model.decrement();
        assertEquals(0, model.getValue());
    }
}
