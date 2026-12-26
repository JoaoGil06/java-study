package shop;

import java.util.ArrayList;
import java.util.List;

/**
 * A small hash map, written by hand: SKU -> units.
 * java.util.Map and java.util.Set are not allowed here. List and arrays are.
 */
public class SkuMap {

    /** One pair inside a bucket. It keeps the SKU, so that two SKUs in the same bucket can be told apart. */
    private static class Entry {
        private final String sku;
        private int units;

        private Entry(String sku, int units) {
            this.sku = sku;
            this.units = units;
        }
    }

    private final int numOfBuckets;
    private final List<List<Entry>> buckets;
    private int size;

    // Step 1
    public SkuMap(int bucketCount) {
        if (bucketCount <= 0) {
            throw new IllegalArgumentException("Bucket count must be at least 1");
        }

        this.numOfBuckets = bucketCount;
        this.buckets = new ArrayList<>();
        for (int i = 0; i < bucketCount; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    // Step 1
    public int bucketOf(String sku) {
        if (sku == null) {
            throw new IllegalArgumentException("SKU is required");
        }

        return Math.floorMod(sku.hashCode(), numOfBuckets);
    }

    // Step 2
    public Integer put(String sku, int units) {
        Entry existing = find(sku);

        if (existing != null) {
            int oldUnits = existing.units;
            existing.units = units;
            return oldUnits;
        }

        buckets.get(bucketOf(sku)).add(new Entry(sku, units));
        size++;
        return null;
    }

    // Step 3
    public Integer get(String sku) {
        Entry entry = find(sku);

        if (entry == null) {
            return null;
        }

        return entry.units;
    }

    // Step 4
    public int size() {
        return size;
    }

    /** Looks only inside the bucket of this SKU. Returns null if the SKU is not there. */
    private Entry find(String sku) {
        for (Entry entry : buckets.get(bucketOf(sku))) {
            if (entry.sku.equals(sku)) {
                return entry;
            }
        }

        return null;
    }
}
