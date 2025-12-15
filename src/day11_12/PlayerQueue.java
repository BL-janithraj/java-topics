package day11_12;

class PlayerQueue {
    private PlayerNode front, rear;

    void enqueue(Player player) {
        PlayerNode node = new PlayerNode(player);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    PlayerNode getFront() {
        return front;
    }
}

