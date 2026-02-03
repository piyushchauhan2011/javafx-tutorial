package com.example.javafxtutorial;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AppController {
    private final GreetingService greetingService = new GreetingService();
    private final CounterModel counterModel = new CounterModel();

    @FXML
    private TextField nameField;

    @FXML
    private Label greetingOutput;

    @FXML
    private Label counterLabel;

    @FXML
    private void initialize() {
        counterLabel.textProperty().bind(counterModel.valueProperty().asString("Count: %d"));
    }

    @FXML
    private void handleGreet() {
        greetingOutput.setText(greetingService.formatGreeting(nameField.getText()));
    }

    @FXML
    private void handleIncrement() {
        counterModel.increment();
    }

    @FXML
    private void handleDecrement() {
        counterModel.decrement();
    }
}
