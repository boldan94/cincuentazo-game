package com.bold.cincuentazo.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Player model.
 *
 * @author Daniel Bolivar
 * @since 2025-12-12
 */
public class PlayerTest {

    @Test
    void testTakeAndLaunchCard() {
        Deck hand = new Deck();
        Player p = new Player("User", hand, true);
        Card c = new Card("A", "pica");

        assertEquals(0, p.getCardsPlayer().getAll().size());
        p.takeACard(c);
        assertEquals(1, p.getCardsPlayer().getAll().size());
        assertEquals("A", p.getCardsPlayer().get(0).getValue());

        p.launchCard(c);
        assertEquals(0, p.getCardsPlayer().getAll().size());
    }

    @Test
    void testHumanFlagAndName() {
        Player p = new Player("User", new Deck(), true);
        assertTrue(p.getHumanPlayer());
        p.setHumanPlayer(false);
        assertFalse(p.getHumanPlayer());

        p.setName("Alice");
        assertEquals("Alice", p.getName());
    }
}
