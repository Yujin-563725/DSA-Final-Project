package com.example.dsafinalproject;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.List;

public class Deck {
    private Queue<Card> queue = new ArrayDeque<>(26);

    /**
     * Create a Queue that initially stores cards into a
     * list, then use collections shuffle to randomize
     * the hands.
     * Then split the deck into two, giving half to
     * each player. (TWO PLAYERS!)
     */
    public Deck(List<Integer> nums) {for (Integer num : nums) {add(new Card(num));}}

    public void add(Card card) {queue.offer(card);}
    public Card remove() {return queue.poll();}

    public void burn(Pile pile) {pile.burn(remove());}

    public int size() {return queue.size();}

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
