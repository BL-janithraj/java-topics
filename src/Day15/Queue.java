package Day15;

class Queue<T extends Comparable<T>> {

    private LinkedList<T> list = new LinkedList<>();

    // UC3: Enqueue (internally uses addLast)
    public void enqueue(T data) {
        list.addLast(data);
    }

    // UC4: Dequeue (from beginning)
    public T dequeue() {
        if (list.head == null) return null;
        T data = list.head.data;
        list.pop();
        return data;
    }

    public T peek() {
        if (list.head == null) return null;
        return list.head.data;
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public void display() {
        list.display();
    }
}

