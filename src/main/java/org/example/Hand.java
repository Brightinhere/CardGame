package org.example;

import java.util.ArrayList;
import java.util.List;

public class Hand implements Comparable<Hand> {
    String playerName;
    boolean isDealer;
    List<Card> cards = new ArrayList<>();

    public Hand() {
    }

    public Hand(String playerName) {
        this.playerName = playerName;
    }

    public Hand(boolean isDealer) {
        this.isDealer = isDealer;
        this.playerName = isDealer ? "Dealer" : null;
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public String displayHand(boolean hidden) {
        StringBuilder handString = new StringBuilder();
        if (hidden) {
            handString.append(cards.getFirst().rank).append(cards.getFirst().suit).append(" ");
        } else {
            for (Card card : cards) {
                handString.append(card.rank).append(card.suit).append(" ");
            }
        }
        return handString.toString().trim();
    }

    public int getPoints() {
        int points = 0;
        int aceCount = 0;
        for (Card card : cards) {
            switch (card.rank) {
                case "2", "3", "4", "5", "6", "7", "8", "9", "10" -> points += Integer.parseInt(card.rank);
                case "J", "Q", "K" -> points += 10;
                case "A" -> {
                    points += 11;
                    aceCount++;
                }
            }
        }
        while (points > 21 && aceCount > 0) {
            points -= 10;
            aceCount--;
        }
        return points;
    }

    public int getInitialDealerPoints() {
        int points = 0;
        Card visibileCard = cards.getFirst();
        switch (visibileCard.rank) {
            case "2", "3", "4", "5", "6", "7", "8", "9", "10" -> points += Integer.parseInt(visibileCard.rank);
            case "J", "Q", "K" -> points += 10;
            case "A" -> {
                points += 11;
            }
        }
        return points;
    }

    public boolean isDealer() {
        return isDealer;
    }

    public boolean isBusted() {
        return this.getPoints() > 21;
    }
    @Override
    public int compareTo(Hand o) {
        int oPoints = (o.getPoints() > 21) ? -1 : o.getPoints();
        int tPoints = (this.getPoints() > 21) ? -1 : this.getPoints();
        return Integer.compare(tPoints, oPoints);
    }
}
