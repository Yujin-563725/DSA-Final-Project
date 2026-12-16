package com.example.dsafinalproject;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Controls the game screen and runs the game.
 * Deals the cards, senses key presses, and updates the screen 60 times per sec.
 *
 * Controls: Player 1 plays a card with Key A and slaps with Key S.
 *           Player 2 plays a card with Key K and slaps with Key L.
 */
public class HelloController {
    @FXML private Label p1Count;
    @FXML private Label p2Count;
    @FXML private ImageView p1IMG;
    @FXML private ImageView p2IMG;
    @FXML private ImageView pileIMG;
    @FXML private Label pileCount;
    @FXML private Label time;
    @FXML private HBox root;
    @FXML private VBox p1Box;
    @FXML private VBox p2Box;
    @FXML private VBox pileBox;
    @FXML private Label info;
    private int n;
    private Pile pile;
    private Deck p1;
    private Deck p2;

    // True when it's player 1's turn to play a card.
    boolean isTurnP1 = true;
    // True if the A key (player 1 play) was pressed this frame.
    boolean A = false;
    // True if the K key (player 2 play) was pressed this frame.
    boolean K = false;
    // True if the S key (player 1 slap) was pressed this frame.
    boolean S = false;
    // True if the L key (player 2 slap) was pressed this frame.
    boolean L = false;
    // True if A was pressed last frame, so one press only counts once.
    boolean pA = false;
    // True if K was pressed last frame, so one press only counts once.
    boolean pK = false;
    // True if S was pressed last frame, so one press only counts once.
    boolean pS = false;
    // True if L was pressed last frame, so one press only counts once.
    boolean pL = false;
    // Becomes true when a player runs out of cards and the game ends.
    boolean stop = false;
    // Time (in milliseconds) when the last card was played.
    long lastMove = 0;
    // Time (in milliseconds) when the last card was burned.
    long lastBurn = 0;
    // Time (in milliseconds) when the last pile was taken.
    long lastTake = 0;
    // Shortest time (in milliseconds) allowed between two plays.
    static final long minTime = 500;
    // How long (in milliseconds) the pile flashes red after a burn.
    static final long burnTime = 250;
    // How long (in milliseconds) the pile flashes yellow after a take.
    static final long takeTime = 250;

    /**
     * Sets up the game.
     * JavaFX calls this after the FXML file is loaded.
     * Shuffles the deck, splits the cards, sets up key listener, and starts the
     * game check loop.
     *
     * Each frame, the loop that allows plays to run, validation checker for slaps,
     * notices when it's valid or a burn, ends the game when a player
     * has no cards left, updates the images, updates the counts
     * and timer on the screen.
     */
    @FXML public void initialize() {
        Timeline timeline = new Timeline();
        p1IMG.setImage(Card.img14);
        p2IMG.setImage(Card.img14);

        pile = new Pile();
        ArrayList<Integer> totalcards = new ArrayList<>();

//        pile.add(new Card(1));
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
                    p1Box.setBackground(new Background(
                            new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    p2Box.setBackground(new Background(
                            new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    if (A && !pA && System.currentTimeMillis()-lastMove > minTime) {
                        System.out.println("p1 played");
                        pile.update(p1.remove());
                        if (pile.checkCounter()) {pile.giveTo(p2); isTurnP1 = false;}
                        if (pile.reset) {isTurnP1 = false; pile.reset = false;}
                        else if (pile.counter == -1) {isTurnP1 = false;}
                        lastMove = System.currentTimeMillis();
                    }
                } else {
                    p2Box.setBackground(new Background(
                            new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    p1Box.setBackground(new Background(
                            new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    if (K && !pK && System.currentTimeMillis()-lastMove > minTime) {
                        System.out.println("p2 played");
                        pile.update(p2.remove());
                        if (pile.checkCounter()) {pile.giveTo(p1); isTurnP1 = true;}
                        if (pile.reset) {isTurnP1 = true; pile.reset = false;}
                        else if (pile.counter == -1) {isTurnP1 = true;}
                        lastMove = System.currentTimeMillis();
                    }
                }
                if (System.currentTimeMillis()-lastTake > takeTime) {
                    p1Count.setBackground(new Background(
                            new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                    p2Count.setBackground(new Background(
                            new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                }

                if (S && !pS) {
                    if (pile.checkValid()) {
                        pile.giveTo(p1); isTurnP1 = true;
                        p1Count.setBackground(new Background(
                                new BackgroundFill(Color.YELLOW, CornerRadii.EMPTY, Insets.EMPTY)
                        ));
                        lastTake = System.currentTimeMillis();
                    }
                    else {
                        p1.burn(pile);
                        pileBox.setBackground(new Background(
                            new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY)
                        ));
                        lastBurn = System.currentTimeMillis();
                    }
                }
                if (L && !pL) {
                    if (pile.checkValid()) {
                        pile.giveTo(p2); isTurnP1 = false;
                        p2Count.setBackground(new Background(
                                new BackgroundFill(Color.YELLOW, CornerRadii.EMPTY, Insets.EMPTY)
                        ));
                        lastTake = System.currentTimeMillis();
                    }
                    else {
                        p2.burn(pile);
                        pileBox.setBackground(new Background(
                            new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY)
                        ));
                        lastBurn = System.currentTimeMillis();
                    }
                }
                if (p1.size()==0) {stop = true;}
                if (p2.size()==0) {stop = true;}

                if (A) {pA = true; A = false;} else {pA = false;}
                if (S) {pS = true; S = false;} else {pS = false;}
                if (K) {pK = true; K = false;} else {pK = false;}
                if (L) {pL = true; L = false;} else {pL = false;}

                if (System.currentTimeMillis()-lastBurn > burnTime) {
                    pileBox.setBackground(new Background(
                        new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)
                    ));
                }
                pileIMG.setImage(pile.getTop().getIMG());
                double timeLeft = (double)(minTime-System.currentTimeMillis()+lastMove) / 1000.0;
                time.setText(String.format("%05.2f", timeLeft<0 ? 0 : timeLeft));
                p1Count.setText(Integer.toString(p1.size()));
                p2Count.setText(Integer.toString(p2.size()));
                pileCount.setText(Integer.toString(pile.size()));
//                info.setText(String.format("%d %b %b %b %d", pile.counter, isTurnP1, pile.reset, stop, System.currentTimeMillis()-lastMove));
            }
        });
        timeline.getKeyFrames().add(keyframe);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
