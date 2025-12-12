package com.bold.cincuentazo.models;

public class Table {

    private Deck cards = new Deck();
    private Card cardOnTable;

    private Integer pointOnTable = 0;

    public void generateCards(){
        String[] types = {"corazon", "diamante", "picas", "trebol"};
        String[] values = {"A",  "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        for(int i = 0; i < types.length; i++){
            for(int j = 0; j < values.length; j++){
                cards.addCard(new Card(values[j], types[i]));
            }
        }
        // barajeo las cartas
        cards.shuffle();
        // imprimo cartas
        cards.printCards();
    }

    public Deck getCards() {
        return cards;
    }

    public Card getCardOnTable(){
        return this.cardOnTable;
    }

    public void setCardOnTable(Card card){
        this.cardOnTable = card;
    }

    public Integer getPointOnTable() {
        return pointOnTable;
    }

    public void setPointOnTable(Integer pointOnTable) {
        this.pointOnTable = pointOnTable;
    }
}
