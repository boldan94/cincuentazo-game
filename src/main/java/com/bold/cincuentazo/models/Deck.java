package com.bold.cincuentazo.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Deck of playing cards with simple operations to add, remove, and inspect cards.
 *
 * @author Daniel Bolivar
 * @since 2025-12-12
 */
public class Deck {
    private List<Card> cards = new ArrayList<>();

    /**
     * Removes and returns the top card of the deck.
     * @return top {@link Card}
     */
    public Card removeTopCard(){
        return cards.remove(0);
    }

    /**
     * Adds a card to the top of the deck.
     * @param card card to add
     */
    public void addCard(Card card){
        cards.add(0, card);
    }

    /**
     * Removes a specific card from the deck.
     * @param card card to remove
     */
    public void launchCard(Card card){
        cards.remove(card);
    }

    /**
     * Adds a card to the bottom of the deck.
     * @param card card to add at bottom
     */
    public void addCardDown(Card card){
        cards.add(card);
    }

    /**
     * Appends a list of cards to the bottom of the deck.
     * @param returned cards to return to deck
     */
    public void returnCard(List<Card> returned){
        this.cards.addAll(returned);
    }

    /**
     * Prints a compact representation of cards to stdout.
     */
    public void printCards(){
        for (Card card : cards){
            System.out.print(card.getValue() + card.getSuit().substring(0,1) +", ");
        }
    }

    /**
     * Shuffles the deck.
     */
    public void shuffle(){
        Collections.shuffle(cards);
    }

    /**
     * Returns a defensive copy of all cards in the deck.
     * @return list copy of cards
     */
    public List<Card> getAll(){
        return new ArrayList<>(cards);
    }

    /**
     * Size of the deck.
     * @return number of cards
     */
    public int size(){
        return cards.size();
    }

    /**
     * Returns the card at index.
     * @param index zero-based position
     * @return {@link Card} at index
     */
    public Card get(int index){
        return cards.get(index);
    }

}
