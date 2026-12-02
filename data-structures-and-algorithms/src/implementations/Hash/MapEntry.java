package implementations.Hash;

/**
 * Represents a key-value entry stored in a hash table.
 *
 * @param <K> key type
 * @param <E> value type
 */
public class MapEntry<K extends Comparable<K>, E> {
    public K key;
    public E value;

    /**
     * Creates a new key-value entry.
     *
     * @param key   entry key
     * @param value entry value
     */
    public MapEntry(K key, E value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Returns the entry as a string.
     *
     * @return string representation in the format {@code <key,value>}
     */
    @Override
    public String toString() {
        return "<" + key + "," + value + ">";
    }
}
