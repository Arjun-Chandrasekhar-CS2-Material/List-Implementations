package list;
/**
 * A doubly linked list implementation of the List interface.
 * @param <T> the type of elements in this list
 */
class DoublyLinkedList<T> implements List<T> 
{
    
    private class Node {
        private T data;
        private Node prev, next;

        Node(T data) { 
            this.data = data; 
            this.prev = this.next = null; 
        }

        public T getData() { return data; }
        public void setData(T data) { this.data = data; }
        public Node getPrev() { return prev; }
        public void setPrev(Node prev) { this.prev = prev; }
        public Node getNext() { return next; }
        public void setNext(Node next) { this.next = next; }
    }

    private Node head, tail;
    private int size;

    public DoublyLinkedList() {
        this.head = this.tail = null;
        this.size = 0;
    }

    public Node getHead() { return this.head; }

    public Node getTail() { return this.tail; }

    /**
     * {@inheritDoc}
     */
    @Override
    public void append(T element) {
        // TODO: fill in this method
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void prepend(T element) {
        // TODO: fill in this method
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void insertAt(int index, T element) {
        // TODO: fill in this method
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public T get(int index) {
        // TODO: fill in this method
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void remove(int index) {
        // TODO: fill in this method
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getLength() {
        return size;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}
