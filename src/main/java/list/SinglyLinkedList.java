package list;

/**
 * A singly linked list implementation of the List interface.
 * @param <T> the type of elements in this list
 */
class SinglyLinkedList<T> implements List<T> {
    
    private class Node {
        private T data;
        private Node next;

        Node(T data) { 
            this.data = data; 
            this.next = null; 
        }

        public T getData() { return data; }
        public void setData(T data) { this.data = data; }
        public Node getNext() { return next; }
        public void setNext(Node next) { this.next = next; }
    }

    private Node head;
    private int size;

    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public Node getHead(){ return this.head; }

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