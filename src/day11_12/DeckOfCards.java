package day11_12;
import java.util.Random;

public class DeckOfCards {

    public static void main(String[] args) {

        String[] suits = { "Clubs", "Diamonds", "Hearts", "Spades" };
        String[] ranks = { "2", "3", "4", "5", "6", "7", "8", "9", "10",
                "Jack", "Queen", "King", "Ace" };

        Card[] deck = new Card[52];
        int index = 0;

        for (String suit : suits) {
            for (int i = 0; i < ranks.length; i++) {
                deck[index++] = new Card(suit, ranks[i], i + 2);
            }
        }

        // Shuffle deck
        Random random = new Random();
        for (int i = 0; i < deck.length; i++) {
            int r = random.nextInt(52);
            Card temp = deck[i];
            deck[i] = deck[r];
            deck[r] = temp;
        }

        // Create Players and Player Queue
        PlayerQueue playerQueue = new PlayerQueue();
        Player[] players = new Player[4];

        for (int i = 0; i < 4; i++) {
            players[i] = new Player("Player " + (i + 1));
            playerQueue.enqueue(players[i]);
        }

        // Distribute 9 cards to each player
        int cardIndex = 0;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 4; j++) {
                players[j].addCard(deck[cardIndex++]);
            }
        }

        // Sort cards for each player
        for (Player p : players) {
            p.sortCards();
        }

        // Print players and their cards (Queue Order)
        PlayerNode current = playerQueue.getFront();
        while (current != null) {
            current.player.showCards();
            current = current.next;
        }
    }
}

