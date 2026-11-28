package com.skillgraph.datastructures;

import java.util.*;

public class MinHeap<T> {
    private final ArrayList<T> heap = new ArrayList<>();
    private final Comparator<T> comparator;

    public MinHeap(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    public void add(T value) {
        heap.add(value);
        int i = heap.size() - 1;
        while (i > 0) {
            int p = (i - 1) / 2;
            if (comparator.compare(heap.get(i), heap.get(p)) >= 0)
                break;
            swap(i, p);
            i = p;
        }
    }

    public T remove() {
        if (heap.isEmpty())
            throw new NoSuchElementException();
        T result = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapify(0);
        }
        return result;
    }

    private void heapify(int i) {
        while (true) {
            int l = 2 * i + 1, r = 2 * i + 2, s = i;
            if (l < heap.size() && comparator.compare(heap.get(l), heap.get(s)) < 0)
                s = l;
            if (r < heap.size() && comparator.compare(heap.get(r), heap.get(s)) < 0)
                s = r;
            if (s == i)
                break;
            swap(i, s);
            i = s;
        }
    }

    private void swap(int a, int b) {
        T t = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, t);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }
}
