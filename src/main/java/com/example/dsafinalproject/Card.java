package com.example.dsafinalproject;

import javafx.scene.image.Image;

import java.util.Objects;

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

    public Card(int num){this.num = num;}

    public int getValue(){return num;}

    //Face values go above 10
    public boolean isFace() {return num == 1 || num >= 11;}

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

    public boolean equals(Card card){return num == card.getValue();}
    public boolean equals (int number) {return num == number;}
}
