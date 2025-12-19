package Day15;

public class ForStackAndMain {
    public static void main(String[] args) {
        // STACK TEST
        System.out.println("Stack Operations:");
        Stack<Integer> stack = new Stack<>();
        stack.push(70);
        stack.push(30);
        stack.push(56);
        stack.display(); // 56 -> 30 -> 70

        while (!stack.isEmpty()) {
            System.out.println("Peek: " + stack.peek());
            System.out.println("Pop: " + stack.pop());
        }

        // QUEUE TEST
        System.out.println("\nQueue Operations:");
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(56);
        queue.enqueue(30);
        queue.enqueue(70);
        queue.display(); // 56 -> 30 -> 70

        while (!queue.isEmpty()) {
            System.out.println("Dequeue: " + queue.dequeue());
        }
    }
}
