package com.example.javafxtutorial;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CounterModel {
    private final IntegerProperty value = new SimpleIntegerProperty(this, "value", 0);

    public IntegerProperty valueProperty() {
        return value;
    }

    public int getValue() {
        return value.get();
    }

    public void increment() {
        value.set(getValue() + 1);
    }

    public void decrement() {
        if (getValue() > 0) {
            value.set(getValue() - 1);
        }
    }
}
