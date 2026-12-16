package com.example.dsafinalproject;

public class Card {
    private int num;

    public Card(int num){this.num = num;}

    public int getValue(){return num;}

    //Face values go above 10
    public boolean isFace() {return num == 0 || num >= 11;}

    public boolean equals(Card card){return num == card.getValue();}

    public boolean equals (int number) {return num == number;}
}
