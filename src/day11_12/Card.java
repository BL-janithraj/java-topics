package day11_12;
class Card {
    String suit;
    String rank;
    int rankValue;

    Card(String suit, String rank, int rankValue) {
        this.suit = suit;
        this.rank = rank;
        this.rankValue = rankValue;
    }

    public String toString() {
        return rank + " of " + suit;
    }
}

