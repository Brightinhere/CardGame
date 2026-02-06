package org.example;

import java.util.List;
import java.util.Scanner;

public class BlackJack {
    public static void main(String[] args) {
        System.out.printf("Welcome to BlackJack! %n");
        Scanner scanner = new Scanner(System.in);

        int numPlayers = getNumPlayers(scanner);

        List<Hand> hands = List.of(new Hand(true), new Hand("Player 1"), new Hand("Player 2"), new Hand("Player 3"), new Hand("Player 4")).subList(0, numPlayers + 1);

        Deck deck = new Deck();
        deck.shuffle();

        initialStart(hands, deck);

        playPlayers(scanner, deck, hands);

        playDealer(deck, hands);

        determineWinners(hands);
    }

    private static int getNumPlayers(Scanner scanner) {
        int numPlayers;
        while (true) {
            System.out.println("How many players? (1-4)");
            String line = scanner.nextLine();
            try {
                numPlayers = Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer between 1 and 4.");
                continue;
            }
            if (numPlayers >= 1 && numPlayers <= 5) {
                return numPlayers;
            }
            System.out.println("Please enter a number between 1 and 4.");
        }
    }

    private static void playPlayers(Scanner scanner, Deck deck, List<Hand> hands) {
        for (int i = 1; i < hands.size(); i++) {
            askForHit(scanner, deck, hands.get(i), i);
        }
    }

    private static void playDealer(Deck deck, List<Hand> hands) {
        Hand dealerHand = hands.getFirst();
        System.out.println("Dealer hand: " + dealerHand.displayHand(false));
        if (dealerHand.getPoints() < 17) {
            while (dealerHand.getPoints() < 17) {
                deck.dealCardToHand(dealerHand);
                System.out.println("Dealer hits: " + dealerHand.displayHand(false));
                System.out.printf("Dealer points: %d%n", dealerHand.getPoints());
                if (dealerHand.getPoints() > 21) {
                    System.out.println("Dealer busts!");
                    return;
                }
            }
        } else {
            System.out.println("Dealer stands.");
        }
    }

    public static void askForHit(Scanner scanner, Deck deck, Hand hand, int index) {
        System.out.println("\f");
//        System.out.println("Player #" + index + " hand: " + hand.displayHand(false) + " (" + hand.getPoints() + ")");
//        System.out.println("Player #" + index + " what would you like to do? (Stand or Hit)");
        System.out.println(hand.playerName + " hand: " + hand.displayHand(false) + " (" + hand.getPoints() + ")");
        System.out.println(hand.playerName + " what would you like to do? (Stand or Hit)");
        String playerChoice;
        playerChoice = scanner.nextLine();
        do {
            if (playerChoice.equalsIgnoreCase("H")) {
                deck.dealCardToHand(hand);
//                System.out.println(hand.displayHand(false));
                System.out.printf(hand.playerName + " cards: %s(%d)%n", hand.displayHand(false), hand.getPoints());
                if (hand.getPoints() > 21) {
                    System.out.println(hand.playerName + " busts!");
                    return;
                }
            } else if (playerChoice.equalsIgnoreCase("S")) {
                break;
            } else {
                System.out.println("Invalid choice. Please enter 'S' to Stand or 'H' to Hit.");
            }
            System.out.println("Stand or Hit? (S/H)");
            playerChoice = scanner.nextLine().toUpperCase();
        } while (true);
    }

    public static void initialStart(List<Hand> hands, Deck deck) {
        for (int i = 0; i < 2; i++) {
            System.out.println("\f");
            System.out.println("Round " + (i + 1) + " deal:");
            int index = 0;
            for (Hand hand : hands) {
                if (hand.isDealer()) {
                    if (hand.cards.size() < 2) {
                        deck.dealCardToHand(hand);
                    }
                    System.out.printf("Dealer cards: %s (%s)%n", hand.displayHand(true), hand.getInitialDealerPoints());
                } else {
                    deck.dealCardToHand(hand);
                    System.out.printf(hand.playerName + " cards: %s(%d)%n", hand.displayHand(false), hand.getPoints());
                }
                index++;
            }
        }
    }

    public static void determineWinners(List<Hand> hands) {
        Hand dealerHand = hands.getFirst();
        for (Hand hand : hands) {
            if (hand.isDealer()) {
                continue;
            }
            if (hand.isBusted()) {
                System.out.println(hand.playerName + " busts!");
                return;
            }
            if (hand.compareTo(dealerHand) > 0) {
                System.out.println(hand.playerName + " wins!");
            } else if (hand.compareTo(dealerHand) < 0) {
                System.out.println(hand.playerName + " lost!");
            } else {
                System.out.println("Tie! Nobody wins");
            }
        }
    }
}
