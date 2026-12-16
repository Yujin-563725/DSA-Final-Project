package com.example.dsafinalproject;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Collections;

public class HelloController {
    @FXML private Label p1Count;
    @FXML private Label p2Count;
    @FXML private Label pileCount;
    @FXML private HBox root;
    @FXML private Label info;
    private int n;
    private Pile pile;
    private Deck p1;
    private Deck p2;

    boolean isTurnP1 = true;
    boolean A = false;
    boolean K = false;
    boolean S = false;
    boolean L = false;
    boolean pA = false;
    boolean pK = false;
    boolean pS = false;
    boolean pL = false;
    boolean stop = false;

    @FXML public void initialize() {
        Timeline timeline = new Timeline();

        pile = new Pile();
        ArrayList<Integer> totalcards = new ArrayList<>();

        pile.add(new Card(1));
        for (int i = 1; i <= 13; i++) {
            totalcards.add(i);
            totalcards.add(i);
            totalcards.add(i);
            totalcards.add(i);
        }
        Collections.shuffle(totalcards);
        int half = totalcards.size()/2;
        p1 = new Deck(totalcards.subList(0,half));
        p2 = new Deck(totalcards.subList(half,totalcards.size()));

        root.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(event -> {
                    if (event.getCode() == KeyCode.A) {A = true;}
                    if (event.getCode() == KeyCode.K) {K = true;}
                    if (event.getCode() == KeyCode.S) {S = true;}
                    if (event.getCode() == KeyCode.L) {L = true;}
                });
            }
        });

        KeyFrame keyframe = new KeyFrame(Duration.millis(1000.0/60.0), event -> {
            if (!stop) {
                if (isTurnP1) {
                    p1Count.setBackground(new Background(
                            new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    p2Count.setBackground(new Background(
                            new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    if (A && !pA) {
                        System.out.println("p1 played");
                        pile.update(p1.remove());
                        if (pile.checkCounter()) {pile.giveTo(p1); isTurnP1 = false;}
                        if (pile.reset) {isTurnP1 = false; pile.reset = false;}
                        else if (pile.counter == -1) {isTurnP1 = false;}
                    }
                } else {
                    p2Count.setBackground(new Background(
                            new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    p1Count.setBackground(new Background(
                            new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    if (K && !pK) {
                        System.out.println("p2 played");
                        pile.update(p2.remove());
                        if (pile.checkCounter()) {pile.giveTo(p2); isTurnP1 = true;}
                        if (pile.reset) {isTurnP1 = true; pile.reset = false;}
                        else if (pile.counter == -1) {isTurnP1 = true;}
                    }
                }
                if (S && !pS) {
                    if (pile.checkValid()) {pile.giveTo(p1); isTurnP1 = true;}
                    else {p1.burn(pile);}
                }
                if (L && !pL) {
                    if (pile.checkValid()) {pile.giveTo(p2); isTurnP1 = false;}
                    else {p2.burn(pile);}
                }
                if (L && !pL && pile.checkValid()) {pile.giveTo(p2);}
                if (p1.size()==0) {stop = true;}
                if (p2.size()==0) {stop = true;}

                if (A) {pA = true; A = false;} else {pA = false;}
                if (S) {pS = true; S = false;} else {pS = false;}
                if (K) {pK = true; K = false;} else {pK = false;}
                if (L) {pL = true; L = false;} else {pL = false;}


                p1Count.setText(Integer.toString(p1.size()));
                p2Count.setText(Integer.toString(p2.size()));
                pileCount.setText(Integer.toString(pile.getTop().getValue()));
                info.setText(String.format("%d %b %b %b", pile.counter, isTurnP1, pile.reset, stop));
            }
        });
        timeline.getKeyFrames().add(keyframe);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
