package com.example.dsafinalproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * The main JavaFX application.
 * Loads the game screen and shows it as a window.
 */
public class HelloApplication extends Application {
    @Override

    /**
     * Sets up and shows the game window.
     * Called by JavaFX.
     * @param stage (The main window that JavaFX gives us.)
     * @throws IOEXception if hello-view.fxml can't be loaded.
     */
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Starts the JavaFX app.
     * @param args (Command line arguments.) NOT USED!
     */
    public static void main(String[] args) {
        launch();
    }
}
