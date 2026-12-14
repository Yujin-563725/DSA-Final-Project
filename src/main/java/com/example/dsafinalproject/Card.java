package com.example.dsafinalproject;

public class Card {
    private int num;

    public Card(int num){
        this.num = num;
    }

    public int getValue(){ return num; }

    //Face values go above 10
    public boolean isFace() {
        if (num >= 11) {
            return true;
        } else {
            return false;
        }
    }

    public boolean equals(Card card){
        return num == card.getValue();
    }

    public boolean equals (int number){
        return num == number;
    }
}
