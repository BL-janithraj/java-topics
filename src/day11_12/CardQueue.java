package day11_12;

class CardQueue {
    private CardNode front, rear;

    void enqueue(Card card) {
        CardNode node = new CardNode(card);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    CardNode getFront() {
        return front;
    }

    // Sort cards by rank (Bubble Sort on Linked List)
    void sortByRank() {
        if (front == null) return;

        boolean swapped;
        do {
            swapped = false;
            CardNode current = front;
            while (current.next != null) {
                if (current.card.rankValue > current.next.card.rankValue) {
                    Card temp = current.card;
                    current.card = current.next.card;
                    current.next.card = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }
}

