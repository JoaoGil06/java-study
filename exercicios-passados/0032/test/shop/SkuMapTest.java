package shop;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

class SkuMapTest {

    @Test
    void findsTheBucket() {
        SkuMap map = new SkuMap(4);
        assertEquals(3, map.bucketOf("MUG"));
        assertEquals(2, map.bucketOf("CAP"));
    }

    @Test
    void negativeHashCodeStillGivesABucket() {
        assertEquals(2, new SkuMap(4).bucketOf("TSHIRT"));
    }

    @Test
    void putReturnsTheOldUnits() {
        SkuMap map = new SkuMap(4);
        assertNull(map.put("MUG", 10));
        assertEquals(10, map.put("MUG", 25));
    }

    @Test
    void getReturnsTheLastUnits() {
        SkuMap map = new SkuMap(4);
        map.put("MUG", 10);
        map.put("MUG", 25);
        assertEquals(25, map.get("MUG"));
    }

    @Test
    void missingSkuGivesNull() {
        assertNull(new SkuMap(4).get("HAT"));
    }

    @Test
    void collisionsKeepBothSkus() {
        SkuMap map = new SkuMap(4);
        map.put("MUG", 10);
        map.put("SOCKS", 7);
        assertEquals(10, map.get("MUG"));
        assertEquals(7, map.get("SOCKS"));
    }

    @Test
    void sizeCountsEachSkuOnce() {
        SkuMap map = new SkuMap(4);
        assertEquals(0, map.size());
        map.put("MUG", 10);
        map.put("SOCKS", 7);
        map.put("MUG", 25);
        assertEquals(2, map.size());
    }

    @Test
    void rejectsLessThanOneBucket() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new SkuMap(0));
        assertEquals("Bucket count must be at least 1", e.getMessage());
    }

    @Test
    void rejectsNullSku() {
        SkuMap map = new SkuMap(4);
        assertEquals("SKU is required", assertThrows(IllegalArgumentException.class, () -> map.bucketOf(null)).getMessage());
        assertEquals("SKU is required", assertThrows(IllegalArgumentException.class, () -> map.put(null, 1)).getMessage());
        assertEquals("SKU is required", assertThrows(IllegalArgumentException.class, () -> map.get(null)).getMessage());
    }

    @Test
    void handlesManySkusQuickly() {
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> {
            SkuMap map = new SkuMap(100_000);
            for (int i = 0; i < 100_000; i++) {
                map.put("SKU-" + i, i);
            }
            for (int i = 0; i < 100_000; i++) {
                assertEquals(i, map.get("SKU-" + i));
            }
            assertEquals(100_000, map.size());
        });
    }
}
