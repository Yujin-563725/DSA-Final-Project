package com.example.dsafinalproject;

import javafx.scene.image.Image;

import java.util.Objects;

/**
 * One playing card in the game.
 * A card only stores its number; Suits + colors don't matter.
 * (1 = Ace, 2-10 = # cards, 11 = Jack...)
 * The card images are loaded once and shared.
 */
public class Card {
    private static final Image img1 = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/1.png")));
    private static final Image img2  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/2.png")));
    private static final Image img3  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/3.png")));
    private static final Image img4  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/4.png")));
    private static final Image img5  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/5.png")));
    private static final Image img6  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/6.png")));
    private static final Image img7  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/7.png")));
    private static final Image img8  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/8.png")));
    private static final Image img9  = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/9.png")));
    private static final Image img10 = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/10.png")));
    private static final Image img11 = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/11.png")));
    private static final Image img12 = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/12.png")));
    private static final Image img13 = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/13.png")));
    public static final Image img14 = new Image(Objects.requireNonNull(Card.class.getResourceAsStream("/com/example/dsafinalproject/cards/14.png")));
    private final int num;

    /**
     * Makes a new card with the given number.
     * @param num (The card's number.)
     */
    public Card(int num){this.num = num;}

    /**
     * Gets the number of this card.
     * @return the card's number.
     */
    public int getValue(){return num;}

    /**
     * Checks if the card is a face card.
     * Ace counts as a face card since it can start challenges. (Why num == 1 is counted!)
     * @return true if the card is an Ace, Jack, Queen, or King.
     */
    //Face values go above 10
    public boolean isFace() {return num == 1 || num >= 11;}

    /**
     * Gets the picture that matches a card's number.
     * @return The PNG of the card. OR the card back if the number isn't 1-13.
     */
    public Image getIMG() {
        switch (num) {
            case 1:
                return img1;
            case 2:
                return img2;
            case 3:
                return img3;
            case 4:
                return img4;
            case 5:
                return img5;
            case 6:
                return img6;
            case 7:
                return img7;
            case 8:
                return img8;
            case 9:
                return img9;
            case 10:
                return img10;
            case 11:
                return img11;
            case 12:
                return img12;
            case 13:
                return img13;
        }
        return img14;
    }

    /**
     * Checks if this card has the same # as another card.
     * @param card (The card to compare with.)
     * @return true if valid.
     */
    public boolean equals(Card card){return num == card.getValue();}

    /**
     * Checks if this card has the given number.
     * @param number (The number to compare with.)
     * @return true if valid.
     */
    public boolean equals (int number) {return num == number;}
}
