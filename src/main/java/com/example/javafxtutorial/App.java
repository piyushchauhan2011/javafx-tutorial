package com.example.javafxtutorial;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("app.fxml"));
            VBox root = loader.load();
            stage.setTitle("JavaFX Tutorial");
            stage.setScene(new Scene(root, 520, 240));
            stage.show();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load FXML", e);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
