package list;

/**
 * An array-based implementation of the List interface.
 * @param <T> the type of elements in this list
 */
class ArrayBasedList<T> implements List<T> {
    
    private static final int DEFAULT_CAPACITY = 10;
    private T[] array;
    private int size;
    
    /**
     * Constructs an empty ArrayBasedList with default capacity.
     */
    @SuppressWarnings("unchecked")
    public ArrayBasedList() {
        this.array = (T[]) new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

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
        // TODO: fill in this method
        return 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isEmpty() {
        // TODO: fill in this method
        return false;
    }
}