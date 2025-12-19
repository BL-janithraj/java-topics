package Day15;

class Stack<T extends Comparable<T>> {

    private LinkedList<T> list = new LinkedList<>();

    // UC1: Push (internally uses addFirst)
    public void push(T data) {
        list.addFirst(data);
    }

    // UC2: Peek
    public T peek() {
        if (list.head == null) return null;
        return list.head.data;
    }

    // UC2: Pop
    public T pop() {
        if (list.head == null) return null;
        T data = list.head.data;
        list.pop();
        return data;
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public void display() {
        list.display();
    }
}

