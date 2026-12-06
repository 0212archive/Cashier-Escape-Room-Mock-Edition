package toko.ds;

import java.util.Arrays;
import java.util.NoSuchElementException;

/** Stack berbasis array dinamis. */
public class MyStack<T> {
    private Object[] data = new Object[4];
    private int size;

    public void push(T value) {
        if (size == data.length) data = Arrays.copyOf(data, size * 2);
        data[size++] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (size == 0) throw new NoSuchElementException("stack kosong");
        T v = (T) data[--size];
        data[size] = null;
        return v;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (size == 0) throw new NoSuchElementException("stack kosong");
        return (T) data[size - 1];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
