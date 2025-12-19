package Day15;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class LinkedListTest {

    // UC7: Search LinkedList to find Node with value 30
    @Test
    void givenLinkedList_whenSearch_shouldReturnNode() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(70);
        list.addFirst(30);
        list.addFirst(56);

        Node<Integer> result = list.search(30);
        assertNotNull(result);
        assertEquals(30, result.data);
    }

    // UC8: Insert 40 after 30
    @Test
    void givenLinkedList_whenInsertAfter_shouldInsertCorrectly() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(70);
        list.addFirst(30);
        list.addFirst(56);

        list.insertAfter(30, 40);

        Node<Integer> node30 = list.search(30);
        assertNotNull(node30.next);
        assertEquals(40, node30.next.data);
    }

    // UC9: Delete 40 and check size
    @Test
    void givenLinkedList_whenDelete_shouldReduceSize() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(70);
        list.addFirst(40);
        list.addFirst(30);
        list.addFirst(56);

        list.delete(40);

        assertNull(list.search(40));
        assertEquals(3, list.size());
    }

    // UC10: Ordered LinkedList sorting test
    @Test
    void givenSortedLinkedList_whenAdded_shouldBeInAscendingOrder() {
        SortedLinkedList<Integer> sortedList = new SortedLinkedList<>();
        sortedList.add(56);
        sortedList.add(30);
        sortedList.add(40);
        sortedList.add(70);

        assertEquals(30, sortedList.head.data);
        assertEquals(40, sortedList.head.next.data);
        assertEquals(56, sortedList.head.next.next.data);
        assertEquals(70, sortedList.head.next.next.next.data);
    }
}

