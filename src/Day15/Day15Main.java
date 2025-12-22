package Day15;

// =====================
// MyMapNode Class
// =====================
class MyMapNode<K, V> {
    K key;
    V value;
    MyMapNode<K, V> next;

    MyMapNode(K key, V value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

// =====================
// LinkedList for Hash Table
// =====================
class MyLinkedList<K, V> {
    MyMapNode<K, V> head;

    public void add(K key, V value) {
        MyMapNode<K, V> current = head;

        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value; // update frequency
                return;
            }
            current = current.next;
        }

        MyMapNode<K, V> newNode = new MyMapNode<>(key, value);
        newNode.next = head;
        head = newNode;
    }

    public V get(K key) {
        MyMapNode<K, V> current = head;
        while (current != null) {
            if (current.key.equals(key))
                return current.value;
            current = current.next;
        }
        return null;
    }

    public void remove(K key) {
        MyMapNode<K, V> current = head;
        MyMapNode<K, V> prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null)
                    head = current.next;
                else
                    prev.next = current.next;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    public void display() {
        MyMapNode<K, V> current = head;
        while (current != null) {
            System.out.println(current.key + " : " + current.value);
            current = current.next;
        }
    }
}

// =====================
// Hash Table Implementation
// =====================
class MyHashTable<K, V> {
    int size;
    MyLinkedList<K, V>[] buckets;

    @SuppressWarnings("unchecked")
    MyHashTable(int size) {
        this.size = size;
        buckets = new MyLinkedList[size];
        for (int i = 0; i < size; i++)
            buckets[i] = new MyLinkedList<>();
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % size;
    }

    public void add(K key) {
        int index = getIndex(key);
        Integer value = (Integer) buckets[index].get(key);

        if (value == null)
            buckets[index].add(key, (V) (Integer) 1);
        else
            buckets[index].add(key, (V) (Integer) (value + 1));
    }

    public void remove(K key) {
        int index = getIndex(key);
        buckets[index].remove(key);
    }

    public void display() {
        for (int i = 0; i < size; i++)
            buckets[i].display();
    }
}

// =====================
// BST Node
// =====================
class BSTNode<T extends Comparable<T>> {
    T data;
    BSTNode<T> left, right;

    BSTNode(T data) {
        this.data = data;
    }
}

// =====================
// Binary Search Tree
// =====================
class BinarySearchTree<T extends Comparable<T>> {
    BSTNode<T> root;

    public void add(T data) {
        root = addRec(root, data);
    }

    private BSTNode<T> addRec(BSTNode<T> root, T data) {
        if (root == null)
            return new BSTNode<>(data);

        if (data.compareTo(root.data) < 0)
            root.left = addRec(root.left, data);
        else
            root.right = addRec(root.right, data);

        return root;
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(BSTNode<T> root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }
}

// =====================
// MAIN CLASS
// =====================
public class Day15Main {
    public static void main(String[] args) {

        // =====================
        // UC 1: Small Sentence
        // =====================
        System.out.println("UC1: Word Frequency");
        String sentence = "To be or not to be";
        MyHashTable<String, Integer> table1 = new MyHashTable<>(10);

        for (String word : sentence.toLowerCase().split(" "))
            table1.add(word);

        table1.display();

        // =====================
        // UC 2: Large Paragraph
        // =====================
        System.out.println("\nUC2: Paragraph Frequency");
        String para = "Paranoids are not paranoid because they are paranoid but because they keep putting themselves deliberately into paranoid avoidable situations";

        MyHashTable<String, Integer> table2 = new MyHashTable<>(20);

        for (String word : para.toLowerCase().split(" "))
            table2.add(word);

        table2.display();

        // =====================
        // UC 3: Remove word
        // =====================
        System.out.println("\nUC3: After Removing 'avoidable'");
        table2.remove("avoidable");
        table2.display();

        // =====================
        // Section 4: BST
        // =====================
        System.out.println("\nSection 4: Binary Search Tree");
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();

        bst.add(56);
        bst.add(30);
        bst.add(70);
        bst.add(22);
        bst.add(40);
        bst.add(60);
        bst.add(95);

        System.out.print("Inorder Traversal: ");
        bst.inorder();
    }
}

