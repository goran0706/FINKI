package implementations.Hash;

/**
 * Implements an open-addressing hash table using linear probing.
 *
 * <p>Collisions are resolved by checking subsequent buckets.
 * Deleted entries are marked with a special tombstone value so that
 * existing probe sequences remain valid.
 *
 * @param <K> key type
 * @param <E> value type
 */
public class OBHT<K extends Comparable<K>, E> implements Cloneable {
    static final int NONE = -1;
    /**
     * Marker representing a previously occupied bucket.
     */
    private final MapEntry<K, E> FORMER = new MapEntry<>(null, null);
    private MapEntry<K, E>[] buckets;
    /**
     * Number of buckets that have been occupied at least once.
     *
     * <p>Deleted buckets remain counted because they contain tombstones.
     */
    private int occupancy;

    /**
     * Creates an open-addressing hash table with the specified capacity.
     *
     * @param m number of buckets
     * @throws IllegalArgumentException if capacity is not positive
     */
    @SuppressWarnings("unchecked")
    public OBHT(int m) {
        if (m <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        buckets = (MapEntry<K, E>[]) new MapEntry[m];
        occupancy = 0;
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
     * <p>Linear probing is used to resolve collisions.
     * Tombstones are skipped, while an empty bucket terminates the search.
     *
     * @param key key to search for
     * @return bucket index if found, otherwise {@link #NONE}
     */
    public int search(K key) {
        int b = hash(key);

        for (int i = 0; i < buckets.length; i++) {
            MapEntry<K, E> entry = buckets[b];

            if (entry == null) {
                return NONE;
            }

            if (entry != FORMER && entry.key.compareTo(key) == 0) {
                return b;
            }

            b = (b + 1) % buckets.length;
        }

        return NONE;
    }

    /**
     * Returns the entry stored at the specified bucket.
     *
     * @param i bucket index
     * @return entry stored at that bucket, or null if empty
     */
    public MapEntry<K, E> getBucket(int i) {
        return buckets[i];
    }

    /**
     * Inserts a key-value pair into the hash table.
     *
     * <p>If the key already exists, its value is replaced.
     * The first available tombstone is reused when possible.
     *
     * @param key key to insert
     * @param val value associated with the key
     */
    public void insert(K key, E val) {
        int b = hash(key);
        int firstFormer = NONE;

        for (int i = 0; i < buckets.length; i++) {
            MapEntry<K, E> entry = buckets[b];

            if (entry == null) {
                int target = firstFormer != NONE ? firstFormer : b;

                buckets[target] = new MapEntry<>(key, val);

                if (firstFormer == NONE) {
                    occupancy++;
                }

                return;
            }

            if (entry == FORMER) {
                if (firstFormer == NONE) {
                    firstFormer = b;
                }
            } else if (entry.key.compareTo(key) == 0) {
                entry.value = val;
                return;
            }

            b = (b + 1) % buckets.length;
        }

        // The table may have no empty buckets but still contain tombstones.
        if (firstFormer != NONE) {
            buckets[firstFormer] = new MapEntry<>(key, val);
        }
    }

    /**
     * Deletes the entry associated with the specified key.
     *
     * <p>The bucket is marked with a tombstone instead of being set to null,
     * preserving the probe sequence for other entries.
     *
     * @param key key to delete
     */
    public void delete(K key) {
        int b = search(key);

        if (b != NONE) {
            buckets[b] = FORMER;
        }
    }

    /**
     * Creates a shallow copy of this hash table.
     *
     * <p>The bucket array is copied, but stored MapEntry objects are shared.
     *
     * @return cloned hash table
     */
    @Override
    @SuppressWarnings("unchecked")
    public OBHT<K, E> clone() {
        try {
            OBHT<K, E> copy = (OBHT<K, E>) super.clone();

            copy.buckets = buckets.clone();

            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /**
     * Returns the contents of the hash table.
     *
     * @return string representation of all occupied and deleted buckets
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < buckets.length; i++) {
            if (buckets[i] != null) {
                sb.append(i).append(": ");

                if (buckets[i] == FORMER) {
                    sb.append("FORMER");
                } else {
                    sb.append(buckets[i]);
                }

                sb.append("\n");
            }
        }

        return sb.toString();
    }
}