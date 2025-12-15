package day11_12;
class Player {
    String name;
    CardQueue cards = new CardQueue();

    Player(String name) {
        this.name = name;
    }

    void addCard(Card card) {
        cards.enqueue(card);
    }

    void sortCards() {
        cards.sortByRank();
    }

    void showCards() {
        System.out.println(name + " Cards:");
        CardNode current = cards.getFront();
        while (current != null) {
            System.out.println("  " + current.card);
            current = current.next;
        }
        System.out.println();
    }
}

