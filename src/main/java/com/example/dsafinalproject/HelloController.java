package com.example.dsafinalproject;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Collections;

public class HelloController {
    @FXML private Label welcomeText;
    private int n;
    private Pile pile;
    private Deck p1;
    private Deck p2;

    @FXML protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML public void initialize() {
        Timeline timeline = new Timeline();

        pile = new Pile();
        ArrayList<Integer> totalcards = new ArrayList<>();

        pile.add(new Card(1));
        for (int i = 2; i < 14; i++) {
            totalcards.add(i);
            totalcards.add(i);
            totalcards.add(i);
            totalcards.add(i);
        }
        Collections.shuffle(totalcards);
        p1 = new Deck(totalcards.subList(0,26));
        p2 = new Deck(totalcards.subList(26,52));

        KeyFrame keyframe = new KeyFrame(Duration.millis(1000.0/60.0), event -> {

            welcomeText.setText(Integer.toString(pile.getTop().getValue()));
        });
        timeline.getKeyFrames().add(keyframe);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
