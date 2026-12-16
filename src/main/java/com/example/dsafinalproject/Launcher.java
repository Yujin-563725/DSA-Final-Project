package com.example.dsafinalproject;

import javafx.application.Application;

/**
 * Separate starting point for the program.
 * Avoids any runtime errors when possible during program setup.
 */
public class Launcher {

    /**
     * Launches {@link HelloApplication}.
     * @param args (Command line arguments, passed onto JavaFX).
     */
    public static void main(String[] args) {
        Application.launch(HelloApplication.class, args);
    }
}
//test