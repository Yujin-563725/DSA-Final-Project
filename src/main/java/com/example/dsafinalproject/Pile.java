package com.example.dsafinalproject;

import java.util.NoSuchElementException;
import java.util.Stack;
import java.util.Iterator;

public class Pile implements Iterable<Card> {
    public Stack<Card> stack = new Stack<>();
    public Card second;
    public Card third;
    public Card bottom;

    public int counter;
    public boolean reset;

    public Pile() {
        second = null;
        third = null;
        bottom = null;
        counter = -1;
        reset = false;
    }

    public void add(Card card) {
        third = second;
        if (!stack.isEmpty()) {second = stack.peek();}
        stack.push(card);
    }

    /**
     * True when the challenged player runs out of chances
     * The player who played the face card would win the pile
     */
    public boolean checkCounter(){
        return counter == 0;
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
        if (stack.isEmpty()) {return false;}
        return checkDouble() || checkSandwich() || checkTopBottom() || checkMarriage();
    }

    private boolean checkDouble() {
        if (second == null) {return false;}
        return getTop().equals(second);
    }
    private boolean checkSandwich() {
        if (third == null) {return false;}
        return getTop().equals(third);
    }
    private boolean checkTopBottom() {
        if (bottom == null) {return false;}
        return getTop().equals(bottom);
    }
    private boolean checkMarriage() {
        if (getTop().equals(12)) {return second.equals(13);}
        else if (getTop().equals(13)) {return second.equals(12);}
        return false;
    }

    private void setCounter(Card card) {
        if (card.equals(0)) {aceFace();}
        else if (card.equals(11)) {jackFace();}
        else if (card.equals(12)) {queenFace();}
        else if (card.equals(13)) {kingFace();}
        reset = true;
    }

    private void jackFace() {counter = 1;}
    private void queenFace() {counter = 2;}
    private void kingFace() {counter = 3;}
    private void aceFace() {counter = 4;}

    // Giving all the cards to the winner's hand and resets the pile.
    public void giveTo(Deck deck){
        Iterator<Card> itr = this.iterator();
        while (itr.hasNext()) {
            Card cur = itr.next();
            deck.add(cur);
        }
        stack = new Stack<>();
        second = null;
        third = null;
        bottom = null;
        counter = -1;
        reset = false;
    }

    public boolean update(Card card) {
//        if (skip) {skip = false; return false;}
        add(card);
        if (card.isFace()) {setCounter(card);}
        else if (counter > 0) {
            counter--;
        } else if (checkCounter()) {
            return true;
        }
        return false;
    }

    @Override
    public Iterator<Card> iterator() {
        return new CardIterator();
    }

    private class CardIterator implements Iterator<Card> {
        private Iterator<Card> itr;

        public CardIterator() {
            itr = stack.iterator();
        }

        @Override
        public boolean hasNext() {
            return itr.hasNext();
        }

        @Override
        public Card next() {
            return itr.next();
        }
    }


    public Card getTop() {
        if (stack.isEmpty()) {return new Card(0);}
        return stack.peek();
    }
}