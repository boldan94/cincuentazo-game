package com.bold.cincuentazo.models;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Deck model.
 *
 * @author Daniel Bolivar
 * @since 2025-12-12
 */
public class DeckTest {

    @Test
    void testAddAndRemoveTopCard() {
        Deck deck = new Deck();
        Card c1 = new Card("A", "pica");
        Card c2 = new Card("K", "corazon");

        deck.addCardDown(c1); // bottom => [c1]
        deck.addCard(c2);     // top    => [c2, c1]

        assertEquals(2, deck.size());
        Card top = deck.removeTopCard();
        assertEquals(c2, top);
        assertEquals(1, deck.size());
        assertEquals(c1, deck.get(0));
    }

    @Test
    void testLaunchCardRemovesSpecificCard() {
        Deck deck = new Deck();
        Card c1 = new Card("10", "trebol");
        Card c2 = new Card("9", "diamante");
        deck.addCardDown(c1);
        deck.addCardDown(c2);

        deck.launchCard(c1);
        assertEquals(1, deck.size());
        assertEquals(c2, deck.get(0));
    }

    @Test
    void testReturnCardAppendsCards() {
        Deck deck = new Deck();
        Card c1 = new Card("2", "pica");
        Card c2 = new Card("3", "corazon");
        List<Card> toReturn = Arrays.asList(c1, c2);

        deck.returnCard(toReturn);
        assertEquals(2, deck.size());
        assertEquals(c1, deck.get(0));
        assertEquals(c2, deck.get(1));
    }

    @Test
    void testGetAllIsDefensiveCopy() {
        Deck deck = new Deck();
        deck.addCardDown(new Card("Q", "diamante"));
        List<Card> snapshot = deck.getAll();
        assertEquals(1, snapshot.size());
        snapshot.clear();
        // underlying deck must not change
        assertEquals(1, deck.size());
    }
}
