package list;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListAlgorithmsTest {

    private SinglyLinkedList<Integer> singlyList;
    private DoublyLinkedList<Integer> doublyList;

    @BeforeEach
    void setUp() {
        singlyList = new SinglyLinkedList<Integer>();
        doublyList = new DoublyLinkedList<Integer>();
    }

    // --- Searching Tests ---

    @Test
    void testSearchInSinglyLinkedListFound() {
        singlyList.append(5);
        singlyList.append(10);
        singlyList.append(15);

        int index = LinkedListAlgorithms.search(singlyList, 10);
        assertEquals(1, index);
    }

    @Test
    void testSearchInSinglyLinkedListNotFound() {
        singlyList.append(5);
        singlyList.append(10);
        singlyList.append(15);

        int index = LinkedListAlgorithms.search(singlyList, 20);
        assertEquals(-1, index);
    }

    @Test
    void testSearchInDoublyLinkedListFound() {
        doublyList.append(5);
        doublyList.append(10);
        doublyList.append(15);

        int index = LinkedListAlgorithms.search(doublyList, 10);
        assertEquals(1, index);
    }

    @Test
    void testSearchInDoublyLinkedListNotFound() {
        doublyList.append(5);
        doublyList.append(10);
        doublyList.append(15);

        int index = LinkedListAlgorithms.search(doublyList, 20);
        assertEquals(-1, index);
    }

    // --- Sorting Tests ---

    @Test
    void testSortSinglyLinkedList() {
        singlyList.append(5);
        singlyList.append(10);
        singlyList.append(1);

        LinkedListAlgorithms.sort(singlyList);

        assertEquals(1, singlyList.get(0));
        assertEquals(5, singlyList.get(1));
        assertEquals(10, singlyList.get(2));
    }

    @Test
    void testSortDoublyLinkedList() {
        doublyList.append(5);
        doublyList.append(10);
        doublyList.append(1);

        LinkedListAlgorithms.sort(doublyList);

        assertEquals(1, doublyList.get(0));
        assertEquals(5, doublyList.get(1));
        assertEquals(10, doublyList.get(2));
    }

    // --- Edge Case Tests ---

    @Test
    void testSearchEmptySinglyLinkedList() {
        int index = LinkedListAlgorithms.search(singlyList, 10);
        assertEquals(-1, index);
    }

    @Test
    void testSearchEmptyDoublyLinkedList() {
        int index = LinkedListAlgorithms.search(doublyList, 10);
        assertEquals(-1, index);
    }

    @Test
    void testSortEmptySinglyLinkedList() {
        LinkedListAlgorithms.sort(singlyList);
        assertTrue(singlyList.isEmpty());
    }

    @Test
    void testSortEmptyDoublyLinkedList() {
        LinkedListAlgorithms.sort(doublyList);
        assertTrue(doublyList.isEmpty());
    }

    @Test
    void testSortSingleElementSinglyLinkedList() {
        singlyList.append(10);
        LinkedListAlgorithms.sort(singlyList);
        assertEquals(10, singlyList.get(0));
    }

    @Test
    void testSortSingleElementDoublyLinkedList() {
        doublyList.append(10);
        LinkedListAlgorithms.sort(doublyList);
        assertEquals(10, doublyList.get(0));
    }

    @Test
    void testSortSinglyLinkedListAlreadySorted() {
        singlyList.append(1);
        singlyList.append(5);
        singlyList.append(10);

        LinkedListAlgorithms.sort(singlyList);

        assertEquals(1, singlyList.get(0));
        assertEquals(5, singlyList.get(1));
        assertEquals(10, singlyList.get(2));
    }

    @Test
    void testSortDoublyLinkedListAlreadySorted() {
        doublyList.append(1);
        doublyList.append(5);
        doublyList.append(10);

        LinkedListAlgorithms.sort(doublyList);

        assertEquals(1, doublyList.get(0));
        assertEquals(5, doublyList.get(1));
        assertEquals(10, doublyList.get(2));
    }

    @Test
    void testSortSinglyLinkedListReverseOrder() {
        singlyList.append(10);
        singlyList.append(5);
        singlyList.append(1);

        LinkedListAlgorithms.sort(singlyList);

        assertEquals(1, singlyList.get(0));
        assertEquals(5, singlyList.get(1));
        assertEquals(10, singlyList.get(2));
    }

    @Test
    void testSortDoublyLinkedListReverseOrder() {
        doublyList.append(10);
        doublyList.append(5);
        doublyList.append(1);

        LinkedListAlgorithms.sort(doublyList);

        assertEquals(1, doublyList.get(0));
        assertEquals(5, doublyList.get(1));
        assertEquals(10, doublyList.get(2));
    }
}
