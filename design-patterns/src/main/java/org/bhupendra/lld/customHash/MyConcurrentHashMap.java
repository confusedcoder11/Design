package org.bhupendra.lld.customHash;



public class MyConcurrentHashMap<K,V> {
//    ✅ Features:
//    Thread-safe, allows concurrent reads and updates.
//    No locking for read.
//    Uses lock striping via synchronized blocks on bins.

//🔍 Structure:
//    Still uses array of buckets.
//    Buckets can be:
//    Empty
//    Node (linked list)
//    TreeNode (tree if bucket > threshold)
//
//💡 Key Points:
//    No global lock.
//    Updates are synchronized on individual bins.
//    Resize uses transfer threads to split work across cores

    private final int SIZE=16;
    private  Object[] locks;
    private MyHashMap<K, V>[] segments;

    public MyConcurrentHashMap() {
        locks = new Object[SIZE];
        segments = new MyHashMap[SIZE];
        for (int i = 0; i < SIZE; i++) {
            locks[i] = new Object();
            segments[i] = new MyHashMap<>();
        }
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % SIZE;
    }

    public void put(K key, V value) {
        int index = getIndex(key);
        synchronized (locks[index]) {
            segments[index].put(key, value);
        }
    }

    public V get(K key) {
        int index = getIndex(key);
        synchronized (locks[index]) {
            return segments[index].get(key);
        }
    }
}
