package com.bold.cincuentazo.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Table model.
 *
 * @author Daniel Bolivar
 * @since 2025-12-12
 */
public class TableTest {

    @Test
    void testGenerateCardsCreates52Shuffled() {
        Table table = new Table();
        table.generateCards();
        assertEquals(52, table.getCards().size());
        // top card should not be null
        assertNotNull(table.getCards().get(0));
    }

    @Test
    void testSetAndGetCardOnTable() {
        Table table = new Table();
        Card c = new Card("K", "pica");
        table.setCardOnTable(c);
        assertEquals(c, table.getCardOnTable());
    }

    @Test
    void testPointOnTableSetterGetter() {
        Table table = new Table();
        table.setPointOnTable(10);
        assertEquals(10, table.getPointOnTable());
    }
}
