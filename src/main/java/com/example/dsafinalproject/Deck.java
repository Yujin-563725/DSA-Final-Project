package com.example.dsafinalproject;

import java.util.ArrayDeque;
import java.util.Queue;

public class Deck {
    private Queue<Card> queue = new ArrayDeque<>();

    /**
     * Create a Queue that initially stores cards into a
     * list, then use collections shuffle to randomize
     * the hands.
     * Then split the deck into two, giving half to
     * each player. (TWO PLAYERS!)
     */
    public Deck(ArrayList<Integer> cards) {
        for (Integer num : cards) {
            queue.add(new Card(num));
        }
    }

    public void add(Card card) {
        queue.offer(card);
    }

    public Card remove() {
        return queue.poll();
    }
}
