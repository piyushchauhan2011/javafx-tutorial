package com.example.javafxtutorial;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
    private final GreetingService greetingService = new GreetingService();
    private final CounterModel counterModel = new CounterModel();

    @Override
    public void start(Stage stage) {
        Label heading = new Label("JavaFX + Unit Tests");
        heading.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();
        nameField.setId("nameField");
        nameField.setPromptText("Type your name");

        Button greetButton = new Button("Greet");
        greetButton.setId("greetButton");
        Label greetingOutput = new Label("Say hi!");
        greetingOutput.setId("greetingOutput");

        greetButton.setOnAction(event ->
            greetingOutput.setText(greetingService.formatGreeting(nameField.getText()))
        );
        nameField.setOnAction(event ->
            greetingOutput.setText(greetingService.formatGreeting(nameField.getText()))
        );

        HBox greetRow = new HBox(10, nameLabel, nameField, greetButton);

        Label counterLabel = new Label();
        counterLabel.setId("counterLabel");
        counterLabel.textProperty().bind(counterModel.valueProperty().asString("Count: %d"));

        Button incrementButton = new Button("+1");
        incrementButton.setId("incrementButton");
        Button decrementButton = new Button("-1");
        decrementButton.setId("decrementButton");
        incrementButton.setOnAction(event -> counterModel.increment());
        decrementButton.setOnAction(event -> counterModel.decrement());

        HBox counterRow = new HBox(10, decrementButton, incrementButton);

        VBox root = new VBox(14, heading, greetRow, greetingOutput, counterLabel, counterRow);
        root.setPadding(new Insets(18));

        stage.setTitle("JavaFX Tutorial");
        stage.setScene(new Scene(root, 520, 240));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
