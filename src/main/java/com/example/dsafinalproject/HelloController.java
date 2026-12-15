package com.example.dsafinalproject;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.util.ArrayList;

public class HelloController {
    private int n;
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML public void initialize() {
        Timeline timeline = new Timeline();

        Pile pile = new Pile();
        ArrayList<Integer> totalcards = new ArrayList<>();

        pile.add(new Card(1));
        for (int i = 2; i < 14; i++) {
            totalcards.add(i);
            totalcards.add(i);
            totalcards.add(i);
            totalcards.add(i);
        }

        KeyFrame keyframe = new KeyFrame(Duration.millis(1000.0/60.0), event -> {

            welcomeText.setText(Integer.toString(pile.getTop().getValue()));
        });
        timeline.getKeyFrames().add(keyframe);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
