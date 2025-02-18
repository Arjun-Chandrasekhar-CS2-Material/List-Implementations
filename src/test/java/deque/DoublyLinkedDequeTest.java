package deque;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class DequeTest {

    private Deque<Integer> deque;

    @BeforeEach
    void setUp() {
        deque = new DoublyLinkedDeque<Integer>();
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
        assertNull(deque.peekLast());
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

    //
