package com.skillgraph.datastructures;

import java.util.*;

public class CustomHashMap<K, V> {
    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K k, V v, Entry<K, V> n) {
            key = k;
            value = v;
            next = n;
        }
    }

    private Entry<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        buckets = (Entry<K, V>[]) new Entry[31];
    }

    private int index(Object key) {
        return (key.hashCode() & 0x7fffffff) % buckets.length;
    }

    public void put(K key, V value) {
        Objects.requireNonNull(key);
        int i = index(key);
        for (Entry<K, V> e = buckets[i]; e != null; e = e.next)
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        buckets[i] = new Entry<>(key, value, buckets[i]);
        size++;
        if (size > buckets.length * 2)
            resize();
    }

    public V get(K key) {
        if (key == null)
            return null;
        for (Entry<K, V> e = buckets[index(key)]; e != null; e = e.next)
            if (e.key.equals(key))
                return e.value;
        return null;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public Set<K> keySet() {
        Set<K> keys = new LinkedHashSet<>();
        for (Entry<K, V> head : buckets)
            for (Entry<K, V> e = head; e != null; e = e.next)
                keys.add(e.key);
        return keys;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Entry<K, V>[] old = buckets;
        buckets = (Entry<K, V>[]) new Entry[old.length * 2 + 1];
        size = 0;
        for (Entry<K, V> head : old)
            for (Entry<K, V> e = head; e != null; e = e.next)
                put(e.key, e.value);
    }

    public int size() {
        return size;
    }
}
