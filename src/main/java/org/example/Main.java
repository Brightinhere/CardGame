package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");
        Deck deck = new Deck();
        for (int i = 0; i <deck.cards.size(); i++) {
            Card dealtCard = deck.dealCard();
            System.out.printf("Dealt card: %s%s%n", dealtCard.rank, dealtCard.suit);
        }
    }
}