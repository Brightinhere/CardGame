package org.example;

import java.util.ArrayList;
import java.util.List;

public class Deck {
    public List<Card> cards;

    public Deck() {
        refillDeck(3);
        System.out.println(cards);
    }

    public Card dealCard() {
        if (cards.size() > 1) {
            return cards.removeFirst();
        } else {
            refillDeck(1);
            return cards.removeFirst();
        }
    }

    public void dealCardToHand(Hand hand) {
        Card dealtCard = dealCard();
        if (dealtCard != null) {
            hand.addCard(dealtCard);
        }
    }

    public void shuffle() {
        for (int i = cards.size() - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            Card temp = cards.get(i);
            cards.set(i, cards.get(j));
            cards.set(j, temp);
        }
    }

    public void refillDeck(int deckSize) {
        String[] suits = {"♥", "♦", "♣", "♠"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        cards = new ArrayList<>();
        for (int i = 0; i < deckSize; i++) {
            for (String suit : suits) {
                for (String rank : ranks) {
                    cards.add(new Card(suit, rank));
                }
            }
        }
    }
}
