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

    public void returnCard(List<Card> returned){
        this.cards.addAll(returned);
    }

    public void printCards(){
        for (Card card : cards){
            System.out.print(card.getValue() + card.getSuit().substring(0,1) +", ");
        }
    }

    public void shuffle(){
        Collections.shuffle(cards);
    }

    public List<Card> getAll(){
        return new ArrayList<>(cards);
    }

    public int size(){
        return cards.size();
    }

    public Card get(int index){
        return cards.get(index);
    }

}
