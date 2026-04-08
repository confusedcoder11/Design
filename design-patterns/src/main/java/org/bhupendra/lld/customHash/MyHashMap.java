package org.bhupendra.lld.customHash;

public class MyHashMap <K,V>{
    static class Entry<K,V>{
        K key;
        V value;
        Entry<K,V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Entry<K,V>[] bucket;
    private int SIZE = 16;

    public MyHashMap() {
        bucket = new Entry[SIZE];
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % SIZE;
    }

    public void put(K key, V value) {
        int idx= getIndex(key);
        Entry<K,V> head = bucket[idx];

        while(head !=null){
            if(head.key.equals(key)){
                head.value = value; // Update value if key already exists
                return;
            }
        }

        Entry<K,V> newEntry = new Entry<>(key, value);
        newEntry.next = bucket[idx];
        bucket[idx] = newEntry;
    }

    public V get(K key) {
        int idx= getIndex(key);
        Entry<K,V> head = bucket[idx];

        while (head != null) {
            if(head.key.equals(key)) {
                return head.value;
            }
        }
        return null;
    }

}
