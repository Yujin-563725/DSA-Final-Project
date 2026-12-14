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

    /**
     * oi make this into proper javadoc oopsies
     * b/c # of chances = face value - 10:
     * for example: Queen's value is 13, 13-10 = 3 chances
     * @return number of chances a face card will give
     */
    public int getChances() {
        if (isFace()){
            return num - 10;
        }
        else {
            return 0;
        }
    }
}
