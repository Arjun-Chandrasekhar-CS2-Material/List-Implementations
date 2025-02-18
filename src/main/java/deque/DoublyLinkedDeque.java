package deque;

/**
 * A doubly linked list implementation of the Deque interface.
 * @param <T> the type of elements in this deque
 */
class DoublyLinkedDeque<T> implements Deque<T> {
    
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

    public DoublyLinkedDeque() {
        this.head = this.tail = null;
        this.size = 0;
    }

    /** {@inheritDoc} */
    @Override
    public void addFirst(T element) {
        // TODO: fill in this method
    }

    /** {@inheritDoc} */
    @Override
    public void addLast(T element) {
        // TODO: fill in this method
    }

    /** {@inheritDoc} */
    @Override
    public T removeFirst() {
        // TODO: fill in this method
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public T removeLast() {
        // TODO: fill in this method
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public T peekFirst() {
        // TODO: fill in this method
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public T peekLast() {
        // TODO: fill in this method
        return null;
    }
}