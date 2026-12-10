package toko.ds;

import java.util.NoSuchElementException;

/** Antrian FIFO berbasis linked list. */
public class MyQueue<T> {
    private static final class Node<T> {
        final T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void enqueue(T value) {
        Node<T> n = new Node<>(value);
        if (tail == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public T dequeue() {
        if (head == null) throw new NoSuchElementException("antrian kosong");
        T v = head.value;
        head = head.next;
        size--;
        if (head == null) tail = null;
        return v;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
