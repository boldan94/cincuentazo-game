package com.bold.cincuentazo.models;

public class Player {

    private String name;
    private Deck cardsPlayer = new Deck();
    private Boolean humanPlayer = false;

    public Player(String name, Deck cardsPlayer, Boolean humanPlayer) {
        this.name = name;
        this.cardsPlayer = cardsPlayer;
        this.humanPlayer = humanPlayer;
    }

    /**
     * Take a card
     * @param card
     */
    public void takeACard(Card card){
        cardsPlayer.addCard(card);
    }

    public void launchCard(Card card){
        cardsPlayer.launchCard(card);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Deck getCardsPlayer() {
        return cardsPlayer;
    }

    public void setCardsPlayer(Deck cardsPlayer) {
        this.cardsPlayer = cardsPlayer;
    }

    public void setHumanPlayer(Boolean humanPlayer) {
        this.humanPlayer = humanPlayer;
    }

    public Boolean getHumanPlayer(){
        return this.humanPlayer;
    }
}
