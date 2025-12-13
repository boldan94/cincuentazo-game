package com.bold.cincuentazo.models;

/**
 * Simple value object representing a playing card (face value and suit).
 *
 * @author Daniel Bolivar
 * @since 2025-12-12
 */
public class Card {

    private String value;
    private String suit;

    /**
     * Creates a card.
     * @param value face value (A, 2..10, J, Q, K)
     * @param suit suit key (corazon, diamante, pica, trebol)
     */
    public Card(String value, String suit) {
        this.value = value;
        this.suit = suit;
    }

    /**
     * Gets face value.
     * @return value string
     */
    public String getValue() {
        return value;
    }

    /**
     * Sets face value.
     * @param value new value
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Gets suit key.
     * @return suit string
     */
    public String getSuit() {
        return suit;
    }

    /**
     * Sets suit key.
     * @param suit new suit
     */
    public void setSuit(String suit) {
        this.suit = suit;
    }
}
