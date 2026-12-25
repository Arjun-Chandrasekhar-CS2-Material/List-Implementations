package list;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SinglyLinkedListTest {

    private List<Integer> list;

    @BeforeEach
    void setUp() {
        list = new SinglyLinkedList<Integer>();
    }

    // Test for append()
    @Test
    void testAppend() {
        list.append(1);
        assertEquals(1, list.get(0));
        assertEquals(1, list.getLength());
    }

    // Test for prepend()
    @Test
    void testPrepend() {
        list.append(2);
        list.prepend(1);
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(2, list.getLength());
    }

    // Test for insertAt()
    @Test
    void testInsertAt() {
        list.append(1);
        list.append(3);
        list.insertAt(1, 2);
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
        assertEquals(3, list.getLength());
    }

    // Test for insertAt() with out of bounds index
    @Test
    void testInsertAtOutOfBounds() {
        list.append(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.insertAt(2, 2));
    }

    // Test for get()
    @Test
    void testGet() {
        list.append(1);
        list.append(2);
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
    }

    // Test for get() with out of bounds index
    @Test
    void testGetOutOfBounds() {
        list.append(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(2));
    }

    // Test for remove()
    @Test
    void testRemove() {
        list.append(1);
        list.append(2);
        list.remove(0);
        assertEquals(2, list.get(0));
        assertEquals(1, list.getLength());
    }

    // Test for remove() with out of bounds index
    @Test
    void testRemoveOutOfBounds() {
        list.append(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }

    // Test for getLength()
    @Test
    void testGetLength() {
        assertEquals(0, list.getLength());
        list.append(1);
        assertEquals(1, list.getLength());
        list.append(2);
        assertEquals(2, list.getLength());
    }

    // Test for isEmpty()
    @Test
    void testIsEmpty() {
        assertTrue(list.isEmpty());
        list.append(1);
        assertFalse(list.isEmpty());
    }

    // Additional tests
    @Test
    void testMultipleOperations() {
        list.append(1);
        list.append(2);
        list.prepend(0);
        list.insertAt(1, 5);
        list.remove(0);
        
        assertEquals(5, list.get(0));
        assertEquals(2, list.get(2));
        assertEquals(3, list.getLength());
    }

    // Test for insertAt() at the end of the list
    @Test
    void testInsertAtEnd() {
        list.append(10);
        list.insertAt(1, 20);

        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(2, list.getLength());
    }

    // Test for insertAt() with a negative index
    @Test
    void testInsertAtNegativeIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.insertAt(-1, 20));
    }

    // Test for get() and remove() with negative indices
    @Test
    void testNegativeIndices() {
        list.append(10);

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertEquals(1, list.getLength());
    }

    // Test removing elements until the list is empty
    @Test
    void testRemoveToEmpty() {
        list.append(10);
        list.append(20);
        list.remove(1);

        assertFalse(list.isEmpty());
        assertEquals(10, list.get(0));
        list.remove(0);

        assertTrue(list.isEmpty());
        assertEquals(0, list.getLength());
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }

    // Test for operations with indices at the boundaries
    @Test
    void testBoundaryOperations() {
        list.prepend(20);
        list.prepend(10);
        list.append(40);
        list.insertAt(2, 30);
        list.remove(1);

        assertEquals(3, list.getLength());
        assertEquals(10, list.get(0));
        assertEquals(30, list.get(1));
        assertEquals(40, list.get(2));
    }

    // Test that the list can hold more than the array-based implementation's default capacity
    @Test
    void testLargeList() {
        for (int i = 0; i < 25; i++) {
            list.append(i);
        }

        assertEquals(25, list.getLength());
        for (int i = 0; i < 25; i++) {
            assertEquals(i, list.get(i));
        }
    }
}