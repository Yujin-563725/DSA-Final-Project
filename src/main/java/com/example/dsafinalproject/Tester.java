package com.example.dsafinalproject;

import java.util.*;

/**
 * Tests for the Card, Deck, and Pile classes.
 */
public class Tester {
    /**
     * Runs all the tests and prints the results.
     * @param args (Command line arguments.)
     */
    public static void main(String[] args) {
        // Test Card class
        System.out.println("Testing Card Class");
        Card card = new Card(5);
        System.out.println("Expected: 5 Actual: " + card.getValue());
        System.out.println("Expected: false Actual: " + card.isFace());
        System.out.println("Expected: true Actual: " + card.equals(new Card(5)));
        System.out.println("Expected: true Actual: " + card.equals(5));

        // Test Deck class
        System.out.println("Testing Deck Class");
        List<Integer> starting = new ArrayList<>();
        starting.add(1);
        starting.add(2);
        Deck deck = new Deck(starting);
        System.out.println("Expected: 1 2 Actual: " + deck);
        System.out.println("Expected: 2 Actual: " + deck.size());
        deck.add(new Card(3));
        System.out.println("Expected: 1 2 3 Actual: " + deck);
        System.out.println("Expected: 1 Actual: " + deck.remove().getValue());
        System.out.println("Expected: 2 3 Actual: " + deck);

        // Test Pile class
        System.out.println("Testing Pile Class");
        Pile pile = new Pile();
        pile.add(new Card(1));
        pile.add(new Card(2));
        System.out.println("Expected: 1 2 Actual: " + pile);
        System.out.println("Expected: 2 Actual: " + pile.getTop().getValue());
        System.out.println("Expected: 2 Actual: " + pile.size());
        pile.add(new Card(2));
        System.out.println("Expected: true Actual: " + pile.checkValid());
        pile.add(new Card(1));
        System.out.println("Expected: true Actual: " + pile.checkValid());
        pile.add(new Card(2));
        System.out.println("Expected: true Actual: " + pile.checkValid());
        pile.add(new Card(12));
        pile.add(new Card(13));
        System.out.println("Expected: true Actual: " + pile.checkValid());
        pile = new Pile();
        System.out.println("Expected: 0 Actual: " + pile.getTop().getValue());
        System.out.println("Expected: false Actual: " + pile.checkValid());


    }
}
