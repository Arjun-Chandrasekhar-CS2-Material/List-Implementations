package deque;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class DoublyLinkedDequeTest {

    private Deque<Integer> deque;

    @BeforeEach
    void setUp() {
        deque = new DoublyLinkedDeque<Integer>(); // Assuming DoublyLinkedDeque is an implementation of Deque
    }

    // Test for addFirst()
    @Test
    void testAddFirst() {
        deque.addFirst(1);
        assertEquals(1, deque.peekFirst());
        assertEquals(1, deque.peekLast());
    }

    // Test for addLast()
    @Test
    void testAddLast() {
        deque.addLast(2);
        assertEquals(2, deque.peekLast());
        assertEquals(2, deque.peekFirst());
    }

    // Test for removeFirst()
    @Test
    void testRemoveFirst() {
        deque.addFirst(1);
        deque.addFirst(2);
        assertEquals(2, deque.removeFirst());
        assertEquals(1, deque.peekFirst());
        assertEquals(1, deque.peekLast());
    }

    // Test for removeFirst() when deque is empty
    @Test
    void testRemoveFirstEmptyDeque() {
        assertThrows(NoSuchElementException.class, () -> deque.removeFirst());
    }

    // Test for removeLast()
    @Test
    void testRemoveLast() {
        deque.addFirst(1);
        deque.addLast(2);
        assertEquals(2, deque.removeLast());
        assertEquals(1, deque.peekFirst());
        assertEquals(1, deque.peekLast());
    }

    // Test for removeLast() when deque is empty
    @Test
    void testRemoveLastEmptyDeque() {
        assertThrows(NoSuchElementException.class, () -> deque.removeLast());
    }

    // Test for peekFirst()
    @Test
    void testPeekFirst() {
        deque.addFirst(1);
        deque.addLast(2);
        assertEquals(1, deque.peekFirst());
    }

    // Test for peekFirst() when deque is empty
    @Test
    void testPeekFirstEmptyDeque() {
        assertThrows(NoSuchElementException.class, () -> deque.peekFirst());
    }

    // Test for peekLast()
    @Test
    void testPeekLast() {
        deque.addFirst(1);
        deque.addLast(2);
        assertEquals(2, deque.peekLast());
    }

    // Test for peekLast() when deque is empty
    @Test
    void testPeekLastEmptyDeque() {
        assertThrows(NoSuchElementException.class, () -> deque.peekLast());
    }

    // Test for combining addFirst, addLast, removeFirst, and removeLast
    @Test
    void testMixedOperations() {
        deque.addFirst(1);
        deque.addLast(2);
        deque.addFirst(3);
        deque.addLast(4);
        
        assertEquals(3, deque.peekFirst());
        assertEquals(4, deque.peekLast());

        assertEquals(3, deque.removeFirst());
        assertEquals(4, deque.removeLast());
        
        assertEquals(1, deque.peekFirst());
        assertEquals(2, deque.peekLast());
        
        deque.removeFirst();
        deque.removeLast();
        assertThrows(NoSuchElementException.class, () -> deque.peekFirst());
        assertThrows(NoSuchElementException.class, () -> deque.peekLast());
    }

    @Test
    void testPeekOperationsDoNotRemoveElements() {
        deque.addFirst(1);
        deque.addLast(2);

        assertEquals(1, deque.peekFirst());
        assertEquals(2, deque.peekLast());
        assertEquals(1, deque.removeFirst());
        assertEquals(2, deque.removeLast());
    }

    @Test
    void testDequeCanBeReusedAfterBecomingEmpty() {
        deque.addFirst(1);
        deque.addLast(2);
        deque.removeFirst();
        deque.removeLast();

        assertThrows(NoSuchElementException.class, () -> deque.peekFirst());
        deque.addLast(3);
        deque.addFirst(2);
        deque.addLast(4);

        assertEquals(2, deque.peekFirst());
        assertEquals(4, deque.peekLast());
        assertEquals(2, deque.removeFirst());
        assertEquals(3, deque.removeFirst());
        assertEquals(4, deque.removeLast());
    }

    @Test
    void testAlternatingOperationsPreserveOrder() {
        deque.addLast(2);
        deque.addFirst(1);
        deque.addLast(4);
        deque.addFirst(0);
        deque.removeLast();
        deque.addLast(3);

        assertEquals(0, deque.removeFirst());
        assertEquals(1, deque.removeFirst());
        assertEquals(2, deque.removeFirst());
        assertEquals(3, deque.removeFirst());
        assertThrows(NoSuchElementException.class, () -> deque.removeFirst());
    }
}
