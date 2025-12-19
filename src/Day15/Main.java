package Day15;

// Node class using Generics and Comparable
class Node<T extends Comparable<T>> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

// UnOrdered LinkedList Implementation
class LinkedList<T extends Comparable<T>> {
    Node<T> head;
    Node<T> tail;
    int size;

    // UC1 & UC2: Add at beginning
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    // UC3: Append at end
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // UC4 & UC8: Insert after a given key
    public void insertAfter(T key, T data) {
        Node<T> current = head;
        while (current != null && !current.data.equals(key)) {
            current = current.next;
        }
        if (current != null) {
            Node<T> newNode = new Node<>(data);
            newNode.next = current.next;
            current.next = newNode;
            if (current == tail) tail = newNode;
            size++;
        }
    }

    // UC5: Delete first element (pop)
    public void pop() {
        if (head != null) {
            head = head.next;
            size--;
        }
    }

    // UC6: Delete last element (popLast)
    public void popLast() {
        if (head == null) return;
        if (head == tail) {
            head = tail = null;
        } else {
            Node<T> current = head;
            while (current.next != tail) {
                current = current.next;
            }
            current.next = null;
            tail = current;
        }
        size--;
    }

    // UC7: Search node
    public Node<T> search(T key) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(key)) return current;
            current = current.next;
        }
        return null;
    }

    // UC9: Delete a specific node
    public void delete(T key) {
        if (head == null) return;
        if (head.data.equals(key)) {
            pop();
            return;
        }
        Node<T> current = head;
        while (current.next != null && !current.next.data.equals(key)) {
            current = current.next;
        }
        if (current.next != null) {
            if (current.next == tail) tail = current;
            current.next = current.next.next;
            size--;
        }
    }

    public int size() {
        return size;
    }

    public void display() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

// UC10: Ordered LinkedList (Sorted)
class SortedLinkedList<T extends Comparable<T>> {
    Node<T> head;

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null || head.data.compareTo(data) > 0) {
            newNode.next = head;
            head = newNode;
            return;
        }
        Node<T> current = head;
        while (current.next != null && current.next.data.compareTo(data) < 0) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
    }

    public void display() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

// Demo Class
public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(70);
        list.addFirst(30);
        list.addFirst(56);
        list.display(); // 56->30->70

        list.insertAfter(30, 40);
        list.display(); // 56->30->40->70

        list.delete(40);
        list.display(); // 56->30->70
        System.out.println("Size: " + list.size());

        SortedLinkedList<Integer> sortedList = new SortedLinkedList<>();
        sortedList.add(56);
        sortedList.add(30);
        sortedList.add(40);
        sortedList.add(70);
        sortedList.display(); // 30->40->56->70
    }
}

