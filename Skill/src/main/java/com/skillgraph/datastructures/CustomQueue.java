package com.skillgraph.datastructures;

import java.util.NoSuchElementException;

public class CustomQueue<T> {
    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T v) {
            value = v;
        }
    }

    private Node<T> front, rear;
    private int size;

    public void enqueue(T value) {
        Node<T> n = new Node<>(value);
        if (rear == null)
            front = rear = n;
        else {
            rear.next = n;
            rear = n;
        }
        size++;
    }

    public T dequeue() {
        if (front == null)
            throw new NoSuchElementException("Queue is empty");
        T v = front.value;
        front = front.next;
        if (front == null)
            rear = null;
        size--;
        return v;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
