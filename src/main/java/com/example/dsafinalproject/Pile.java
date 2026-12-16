package com.example.dsafinalproject;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Stack;
import java.util.Iterator;

/**
 * The center pile that players place cards into during the game.
 * Played cards are kept in a stack, due to a stack being FIFO, LILO.
 * This allows for easy visibility of the most recently placed cards.
 * Burned cards are kept in a separate list.
 *  Whoever wins the pile gets both the stack and the burned cards.
 */
public class Pile implements Iterable<Card> {
    private Stack<Card> stack;
    private ArrayList<Card> burned;
    private Card second;
    private Card third;
    private Card bottom;

    public int counter;
    public boolean reset;

    //Makes a new empty pile with no challenges going on.
    public Pile() {
        stack = new Stack<>();
        burned = new ArrayList<>();
        second = null;
        third = null;
        bottom = null;
        counter = -1;
        reset = false;
    }

    /**
     * Puts a card on top of the pile, then remembers the second,
     * third, and bottom card so the slaps can be checked.
     * @param card (the card placed on top).
     */
    public void add(Card card) {
        third = second;
        if (!stack.isEmpty()) {second = stack.peek();}
        else {bottom = card;}
        stack.push(card);
    }

    /**
     * Adds a card to the burned cards.
     * Burned cards are separate from the tracked pile to not confuse the program.
     * -> Used to be given to the winner of the pile.
     * @param card (the card being burned).
     */
    public void burn(Card card) {burned.add(card);}

    /**
     * True when the challenged player runs out of chances
     * The player who played the face card would win the pile
     * @return true boolean if the counter has reached 0.
     */
    public boolean checkCounter(){
        return counter == 0;
    }

    /**
     * Checks if any slap is valid by using other challenges and requirements.
     * @see #checkDouble()
     * @see #checkSandwich()
     * @see #checkTopBottom()
     * @see #checkMarriage()
     * @return true boolean if the slap is valid, false if it isn't.
     */
    public boolean checkValid() {
        if (stack.isEmpty()) {return false;}
        return checkDouble() || checkSandwich() || checkTopBottom() || checkMarriage();
    }

    /**
     * Checks for a double: When the top two cards have the same #.
     * @return true boolean if valid.
     */
    private boolean checkDouble() {
        if (second == null) {return false;}
        return getTop().equals(second);
    }

    /**
     * Checks for a sandwich: When the top card matches the card (two cards below),
     * because of the one different card sandwiched in-between.
     * @return true boolean if valid.
     */
    private boolean checkSandwich() {
        if (third == null) {return false;}
        return getTop().equals(third);
    }

    /**
     * Checks for a Top-Bottom: When the top card matches the very
     * first card placed on the pile.
     * @return true boolean if valid.
     */
    private boolean checkTopBottom() {
        if (bottom == null) {return false;}
        return getTop().equals(bottom);
    }

    /**
     * Checks for a Marriage: When either a King or Queen are on top
     * each other, in any order.
     * @return true boolean if valid.
     */
    private boolean checkMarriage() {
        if (second == null) {return false;}
        if (getTop().equals(12)) {return second.equals(13);}
        else if (getTop().equals(13)) {return second.equals(12);}
        return false;
    }


    /**
     * Starts a face challenge by setting the counter to the #
     * of chances the other player gets for a specific face card.
     *
     * @param card (The face card that was just played).
     */
    private void setCounter(Card card) {
        if (card.equals(1)) {aceFace();}
        else if (card.equals(11)) {jackFace();}
        else if (card.equals(12)) {queenFace();}
        else if (card.equals(13)) {kingFace();}
        reset = true;
    }

    /**
     * Face card methods that showcase the amount of possible chances the
     * player has against the challenge.
     */
    private void jackFace() {counter = 1;}
    private void queenFace() {counter = 2;}
    private void kingFace() {counter = 3;}
    private void aceFace() {counter = 4;}

    /**
     * Gives all the cards to the winner's deck.
     * Resets the pile so it's empty.
     * @param deck (The deck of the player who won the pile).
     */
    public void giveTo(Deck deck){
        for (Card cur : this) {deck.add(cur);}
        stack.clear();
        burned.clear();
        second = null;
        third = null;
        bottom = null;
        counter = -1;
        reset = false;
    }

    /**
     * Plays a card onto the pile.
     * Detects whether it is a face card and starts counter if needed.
     * Otherwise if a challenge is happening, the chance counter ticks down.
     * @param card (The card being played).
     */
    public void update(Card card) {
        add(card);
        if (card.isFace()) {setCounter(card);}
        else if (counter > 0) {
            counter--;
        }
    }

    /**
     * Makes an iterator that goes thru the stack cards first
     * then the burned cards.
     * @return an iterator over every card in the pile.
     */
    @Override
    public Iterator<Card> iterator() {return new CardIterator();}

    /**
     * Iterator that goes thru the stack (bottom to top) and
     * then goes thru the burned cards.
     */
    private class CardIterator implements Iterator<Card> {
        private final Iterator<Card> itr;
        private final Iterator<Card> itr2;

        //Makes an iterator starting at the bottom of the stack.
        public CardIterator() {
            itr = stack.iterator();
            itr2 = burned.iterator();
        }

        /**
         * Checks for leftover cards in the stack or burned cards.
         * @return true if valid.
         */
        @Override
        public boolean hasNext() {return itr.hasNext() || itr2.hasNext();}

        /**
         * Gets the next card, going thru the stack
         * before the burned cards.
         * @return the next card.
         */
        @Override
        public Card next() {
            if (itr.hasNext()) {return itr.next();}
            return itr2.next();
        }
    }

    /**
     * Gets the top card of the pile w/o removing it.
     * @return the top card, or a blank if the pile is empty.
     */
    public Card getTop() {
        if (stack.isEmpty()) {return new Card(0);}
        return stack.peek();
    }

    /**
     * Gets how many cards are in the stack.
     * Burned cards are not counted.
     * @return # of cards in a stack.
     */
    public int size() {return stack.size();}

    /**
     * Lists the card #'s in the pile.
     * (Stack first, the burned cards).
     * Used for testing!
     * @return the card #'s as a string.
     */
    @Override
    public String toString() {
        String out = "";
        for (Card cur : this) {out += cur.getValue() + " ";}
        return out;
    }
}