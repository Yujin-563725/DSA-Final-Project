package com.example.dsafinalproject;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.List;

/**
 * A player's hand of cards, kept face down.
 * Uses a queue so cards are played from the front and cards
 * that are won go to the back. FILO!
 */
public class Deck {
    private Queue<Card> queue = new ArrayDeque<>(26);

    /**
     * Create a Queue that initially stores cards into a
     * list, then use collections shuffle to randomize
     * the hands.
     * Then split the deck into two, giving half to
     * each player. (TWO PLAYERS!)
     * @param nums (The card #'s to put in this deck.)
     */
    public Deck(List<Integer> nums) {for (Integer num : nums) {add(new Card(num));}}

    /**
     * Adds a card to the bottom of the deck.
     * @param card (The card to add).
     */
    public void add(Card card) {queue.offer(card);}

    /**
     * Takes the top card off the deck so it can be played.
     * @return the top card, or null if deck is empty.
     */
    public Card remove() {return queue.poll();}

    /**
     * Burns a card as a penalty for when a bad slap occurs.
     * The top card of player's deck is moved into the pile's burned cards.
     * @param pile (The player's pile that gets the burned card.)
     */
    public void burn(Pile pile) {pile.burn(remove());}

    /**
     * Gets how many cards are left in the deck.
     * @return the # of cards in the deck.
     */
    public int size() {return queue.size();}

    /**
     * Lists the card #'s in the deck from top to bottom,
     * seperated by spaces.
     * Used for testing.
     * @return the card #'s as a string.
     */
    @Override
    public String toString() {
        String out = "";
        for (Card card : queue) {
            int n = card.getValue();
            out += n + " ";
        }
        return out;
    }
}
