package com.skillgraph.datastructures;

import java.util.ArrayList;
import java.util.EmptyStackException;

public class CustomStack<T> {
    private final ArrayList<T> data = new ArrayList<>();

    public void push(T value) {
        data.add(value);
    }

    public T pop() {
        if (data.isEmpty())
            throw new EmptyStackException();
        return data.remove(data.size() - 1);
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }
}
