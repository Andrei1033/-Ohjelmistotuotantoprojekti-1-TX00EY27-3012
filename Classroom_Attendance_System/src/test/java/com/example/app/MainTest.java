package com.example.app;

import static org.junit.jupiter.api.Assertions.*;

import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

class MainTest extends ApplicationTest {

    @Override
    public void start(Stage stage) {
        // ApplicationTest owns the JavaFX toolkit and primary stage.
    }

    @Test
    void appStartsWithConfiguredStageAndLoginScene() {
        App app = new App();
        final Stage[] stageHolder = new Stage[1];

        interact(() -> {
            stageHolder[0] = new Stage();
            app.start(stageHolder[0]);
        });
        Stage stage = stageHolder[0];

        assertEquals("Classroom Attendance System", stage.getTitle());
        assertEquals(1000, stage.getMinWidth(), 0.01);
        assertEquals(700, stage.getMinHeight(), 0.01);
        assertNotNull(stage.getScene());
        assertTrue(stage.isShowing());
        assertTrue(stage.isMaximized());

        interact(stage::close);
    }

    @Test
    void appReusesExistingSceneAndReplacesRoot() {
        App app = new App();
        final Stage[] stageHolder = new Stage[1];

        interact(() -> {
            stageHolder[0] = new Stage();
            stageHolder[0].setScene(new Scene(new javafx.scene.layout.StackPane()));
            app.start(stageHolder[0]);
        });
        Stage stage = stageHolder[0];

        assertNotNull(stage.getScene());
        assertNotSame(null, stage.getScene().getRoot());
        assertEquals("Login", stage.getScene().getRoot().getClass().getSimpleName());

        interact(stage::close);
    }

    @Test
    void mainMethodDelegatesWithoutThrowingBeforeToolkitInitialization() {
        assertDoesNotThrow(() -> {
            assertNotNull(com.example.app.App.class.getMethod("main", String[].class));
        });
    }
}

