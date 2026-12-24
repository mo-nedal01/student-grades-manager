package Assignment_01;


import java.util.Objects;

public class ArrayBag<T> {

    private T[] items;
    private int capacity;
    private int size;

    public ArrayBag(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid Capacity");
        }

        this.capacity = capacity;
        this.items = (T[]) new Object[capacity];
        this.size = 0;
    }

    // Check If Bag Is Full
    public boolean isFull() {
        return size == capacity;
    }

    // Check If Bag Is Empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Return Number Of Items
    public int size() {
        return size;
    }

    // Add Item
    public boolean add(T item) {

        if (isFull()) {
            return false;
        }

        items[size] = item;
        size++;

        return true;
    }

    // Search For Item Index
    private int indexOf(T item) {

        for (int i = 0; i < size; i++) {

            if (Objects.equals(items[i], item)) {
                return i;
            }
        }

        return -1;
    }

    // Check If Item Exists
    public boolean contains(T item) {
        return indexOf(item) != -1;
    }

    // Count Item Frequency
    public int frequencyOf(T item) {

        int count = 0;

        for (int i = 0; i < size; i++) {

            if (Objects.equals(items[i], item)) {
                count++;
            }
        }

        return count;
    }

    // Remove One Occurrence Of Item
    public boolean remove(T item) {

        int index = indexOf(item);

        if (index == -1) {
            return false;
        }

        for (int i = index; i < size - 1; i++) {
            items[i] = items[i + 1];
        }

        size--;
        items[size] = null;

        return true;
    }
}

