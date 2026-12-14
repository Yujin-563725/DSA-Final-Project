package com.example.dsafinalproject;

import java.util.Stack;

public class Pile {
    private Stack<Card> stack = new Stack<>();
    private Card second;
    private Card third;
    private Card bottom;

    private int counter;
    private boolean inChallenge; //erm used to check if someone challenged another

    public Pile() {
        second = null;
        third = null;
        bottom = null;
        inChallenge = false;
    }

    public void add(Card card) {
        third = second;
        second = stack.peek();
        stack.add(card);
    }

    /**
     * True when the challenged player runs out of chances
     * The player who played the face card would win the pile
     */
    public boolean challengeFailed(){
        return inChallenge && counter == 0;
    }

    /**
     * Checks if any slap is valid by using other check
     * @see #checkDouble()
     * @see #checkSandwich()
     * @see #checkTopBottom()
     * @see #checkMarriage() is this documented right
     * @return boolean true or false
     */
    public boolean checkValid() {
        return checkDouble() || checkSandwich() || checkTopBottom()
                || checkMarriage();
    }

    private boolean checkDouble() {
        return false;
    }

    private boolean checkSandwich() {
        return false;
    }

    private boolean checkTopBottom() {
        return false;
    }

    private boolean checkMarriage() {
        return false;
    }

    // Giving all the cards to the winner's hand and resets the pile.
    public void giveTo(Deck deck){

    }
}