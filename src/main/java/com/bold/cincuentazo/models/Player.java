package com.bold.cincuentazo.models;

/**
 * Represents a player in the Cincuentazo game.
 * Holds player name, hand (deck) and whether it is a human player.
 *
 * @author Daniel Bolivar
 * @since 2025-12-12
 */
public class Player {

    private String name;
    private Deck cardsPlayer = new Deck();
    private Boolean humanPlayer = false;

    /**
     * Creates a player instance.
     * @param name player display name
     * @param cardsPlayer deck representing player's hand
     * @param humanPlayer true if human-controlled, false if computer
     */
    public Player(String name, Deck cardsPlayer, Boolean humanPlayer) {
        this.name = name;
        this.cardsPlayer = cardsPlayer;
        this.humanPlayer = humanPlayer;
    }

    /**
     * Takes a card from the main deck into player's hand (adds on top).
     * @param card card to add to hand
     */
    public void takeACard(Card card){
        cardsPlayer.addCard(card);
    }

    /**
     * Removes the given card from player's hand.
     * @param card card to remove
     */
    public void launchCard(Card card){
        cardsPlayer.launchCard(card);
    }

    /**
     * Player name.
     * @return name string
     */
    public String getName() {
        return name;
    }

    /**
     * Sets player name.
     * @param name new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns player's hand deck.
     * @return deck (hand)
     */
    public Deck getCardsPlayer() {
        return cardsPlayer;
    }

    /**
     * Replaces player's hand deck.
     * @param cardsPlayer new hand deck
     */
    public void setCardsPlayer(Deck cardsPlayer) {
        this.cardsPlayer = cardsPlayer;
    }

    /**
     * Sets whether the player is human-controlled.
     * @param humanPlayer true if human, false if computer
     */
    public void setHumanPlayer(Boolean humanPlayer) {
        this.humanPlayer = humanPlayer;
    }

    /**
     * Returns whether the player is human-controlled.
     * @return true if human, false otherwise
     */
    public Boolean getHumanPlayer(){
        return this.humanPlayer;
    }
}
