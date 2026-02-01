package com.example.javafxtutorial;

import javafx.stage.Stage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.control.LabeledMatchers.hasText;

@Tag("ui")
class AppUiTest extends ApplicationTest {
    @Override
    public void start(Stage stage) {
        new App().start(stage);
    }

    @Test
    void greetsUserFromUi() {
        clickOn("#nameField").write("Piyush");
        clickOn("#greetButton");
        verifyThat("#greetingOutput", hasText("Hello, Piyush!"));
    }
}
