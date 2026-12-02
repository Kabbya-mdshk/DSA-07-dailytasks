package oy.tol.tra;

public class QueueImplementation<E> implements QueueInterface<E> {

    private Object[] itemArray;
    private int capacity;
    private int head = 0;
    private int tail = 0;
    private int size = 0;
    private static final int DEFAULT_QUEUE_SIZE = 10;

    public QueueImplementation() throws QueueAllocationException {
        this(DEFAULT_QUEUE_SIZE);
    }

    public QueueImplementation(int capacity) throws QueueAllocationException {
        if (capacity < 2) {
            throw new QueueAllocationException("Queue capacity must be at least 2");
        }
        try {
            itemArray = new Object[capacity];
        } catch (OutOfMemoryError e) {
            throw new QueueAllocationException("Could not allocate room for the queue");
        }
        this.capacity = capacity;
    }

    @Override
    public int capacity() {
        return capacity;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void enqueue(E element) throws QueueAllocationException, NullPointerException {
        if (element == null) {
            throw new NullPointerException("Cannot add null to the queue");
        }
        if (size == capacity) {
            reallocate();
        }
        itemArray[tail] = element;
        tail = (tail + 1) % capacity;
        size++;
    }

    private void reallocate() throws QueueAllocationException {
        int newCapacity = capacity * 2;
        Object[] newArray;
        try {
            newArray = new Object[newCapacity];
        } catch (OutOfMemoryError e) {
            throw new QueueAllocationException("Could not grow the queue");
        }
        for (int index = 0; index < size; index++) {
            newArray[index] = itemArray[(head + index) % capacity];
        }
        itemArray = newArray;
        head = 0;
        tail = size;
        capacity = newCapacity;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E dequeue() throws QueueIsEmptyException {
        if (isEmpty()) {
            throw new QueueIsEmptyException("Cannot dequeue from an empty queue");
        }
        E element = (E) itemArray[head];
        itemArray[head] = null;
        head = (head + 1) % capacity;
        size--;
        return element;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E element() throws QueueIsEmptyException {
        if (isEmpty()) {
            throw new QueueIsEmptyException("Cannot get element from an empty queue");
        }
        return (E) itemArray[head];
    }

    @Override
    public void clear() {
        itemArray = new Object[capacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        for (int index = 0; index < size; index++) {
            builder.append(itemArray[(head + index) % capacity]);
            if (index < size - 1) {
                builder.append(", ");
            }
        }
        builder.append("]");
        return builder.toString();
    }
}