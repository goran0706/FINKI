package implementations.Hash;

import implementations.SLL.SLLNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Implements a chained hash table using separate chaining.
 *
 * <p>Each bucket contains a singly linked list of key-value entries.
 * Collisions are handled by storing multiple entries in the same bucket.
 *
 * @param <K> key type
 * @param <E> value type
 */
public class CBHT<K extends Comparable<K>, E> {
    private final SLLNode<MapEntry<K, E>>[] buckets;

    /**
     * Creates a chained hash table with the specified capacity.
     *
     * @param m number of buckets
     * @throws IllegalArgumentException if capacity is not positive
     */
    @SuppressWarnings("unchecked")
    public CBHT(int m) {
        if (m <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        buckets = (SLLNode<MapEntry<K, E>>[]) new SLLNode[m];
    }

    /**
     * Calculates the bucket index for the specified key.
     *
     * @param key key to hash
     * @return corresponding non-negative bucket index
     */
    private int hash(K key) {
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    /**
     * Searches for an entry with the specified key.
     *
     * @param key key to search for
     * @return node containing the entry, or null if not found
     */
    public SLLNode<MapEntry<K, E>> search(K key) {
        int b = hash(key);

        SLLNode<MapEntry<K, E>> current = buckets[b];

        while (current != null) {
            if (current.getElement().key.compareTo(key) == 0) {
                return current;
            }

            current = current.getSucc();
        }

        return null;
    }

    /**
     * Inserts a key-value pair into the hash table.
     *
     * <p>If the key already exists, its value is replaced.
     *
     * @param key key to insert
     * @param val value associated with the key
     */
    public void insert(K key, E val) {
        SLLNode<MapEntry<K, E>> existing = search(key);

        if (existing != null) {
            existing.setElement(new MapEntry<>(key, val));
            return;
        }

        int b = hash(key);

        buckets[b] = new SLLNode<>(new MapEntry<>(key, val), buckets[b]);
    }

    /**
     * Deletes the entry associated with the specified key.
     *
     * @param key key to delete
     */
    public void delete(K key) {
        int b = hash(key);

        List<MapEntry<K, E>> entries = new ArrayList<>();

        SLLNode<MapEntry<K, E>> current = buckets[b];

        while (current != null) {
            MapEntry<K, E> entry = current.getElement();

            if (entry.key.compareTo(key) != 0) {
                entries.add(entry);
            }

            current = current.getSucc();
        }

        // Rebuild the bucket without the deleted entry.
        // This avoids modifying SLLNode links across package boundaries.
        buckets[b] = null;

        for (int i = entries.size() - 1; i >= 0; i--) {
            buckets[b] = new SLLNode<>(entries.get(i), buckets[b]);
        }
    }

    /**
     * Returns the contents of the hash table.
     *
     * @return string representation of all non-empty buckets
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < buckets.length; i++) {
            SLLNode<MapEntry<K, E>> current = buckets[i];

            if (current != null) {
                sb.append(i).append(": ");

                while (current != null) {
                    sb.append(current.getElement()).append(" ");
                    current = current.getSucc();
                }

                sb.append("\n");
            }
        }

        return sb.toString();
    }
}