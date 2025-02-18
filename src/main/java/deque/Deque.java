package deque;

/**
 * A deque interface extending the List interface.
 * @param <T> the type of elements in this deque
 */
public interface Deque<T> {

    /**
     * Adds an element to the front of the deque.
     * @param element the element to add
     */
    void addFirst(T element);

    /**
     * Adds an element to the back of the deque.
     * @param element the element to add
     */
    void addLast(T element);

    /**
     * Removes and returns the first element of the deque.
     * @return the removed element
     * @throws NoSuchElementException if the deque is empty
     */
    T removeFirst();

    /**
     * Removes and returns the last element of the deque.
     * @return the removed element
     * @throws NoSuchElementException if the deque is empty
     */
    T removeLast();

    /**
     * Retrieves, but does not remove, the first element of the deque.
     * @return the first element
     * @throws NoSuchElementException if the deque is empty
     */
    T peekFirst();

    /**
     * Retrieves, but does not remove, the last element of the deque.
     * @return the last element
     * @throws NoSuchElementException if the deque is empty
     */
    T peekLast();
}
