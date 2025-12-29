package Collection;

import java.util.PriorityQueue;

public class PriorityQueueProgram {
    public static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue();
        pq.add(10);
        pq.add(1);
        pq.add(60);
//        pq.add(10);
        pq.add(20);
        pq.add(20);
 System.out.println(pq.peek());
 System.out.println(pq.poll());
 System.out.println(pq);

    }
}
