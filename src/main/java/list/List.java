package list;

/**
 * A generic interface for a list data structure.
 * @param <T> the type of elements in this list
 */
public interface List<T> {

    /**
     * Appends an element to the end of the list.
     * @param element the element to append
     */
    void append(T element);

    /**
     * Prepends an element to the beginning of the list.
     * @param element the element to prepend
     */
    void prepend(T element);

    /**
     * Inserts an element at a specified index.
     * @param index the index at which to insert
     * @param element the element to insert
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    void insertAt(int index, T element);

    /**
     * Retrieves the element at the specified index.
     * @param index the index of the element to retrieve
     * @return the element at the specified index
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    T get(int index);

    /**
     * Removes the element at the specified index.
     * @param index the index of the element to remove
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    void remove(int index);

    /**
     * Returns the number of elements in the list.
     * @return the length of the list
     */
    int getLength();

    /**
     * Checks if the list is empty.
     * @return true if the list is empty, false otherwise
     */
    boolean isEmpty();
}