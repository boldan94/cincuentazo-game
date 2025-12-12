package com.bold.cincuentazo.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Card> cards = new ArrayList<>();

    public Card removeTopCard(){
        return cards.remove(0);
    }

    public void addCard(Card card){
        cards.add(0, card);
    }

    public void launchCard(Card card){
        cards.remove(card);
    }

    public void addCardDown(Card card){
        cards.add(card);
    }

    public void  returnCard(List<Card> cards){
        cards.addAll(cards);
    }

    public void printCards(){
        for (Card card : cards){
            System.out.print(card.getSuit() + " " + card.getValue() + ", ");
        }
    }

    public void shuffle(){
        Collections.shuffle(cards);
    }

}
