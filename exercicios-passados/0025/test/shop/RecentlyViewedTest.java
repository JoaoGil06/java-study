package shop;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RecentlyViewedTest {

    @Test
    void mostRecentComesFirst() {
        RecentlyViewed viewed = new RecentlyViewed(3);

        viewed.view("TSHIRT-M");
        viewed.view("MUG");

        assertEquals(List.of("MUG", "TSHIRT-M"), viewed.codes());
        assertEquals(2, viewed.size());
    }

    @Test
    void theOldestIsDroppedWhenFull() {
        RecentlyViewed viewed = new RecentlyViewed(3);

        viewed.view("A");
        viewed.view("B");
        viewed.view("C");
        viewed.view("D");

        assertEquals(List.of("D", "C", "B"), viewed.codes());
    }

    @Test
    void viewingAgainMovesItToTheFront() {
        RecentlyViewed viewed = new RecentlyViewed(3);

        viewed.view("A");
        viewed.view("B");
        viewed.view("C");
        viewed.view("A");

        assertEquals(List.of("A", "C", "B"), viewed.codes());
    }

    @Test
    void aMillionViewsKeepOnlyTheCapacity() {
        RecentlyViewed viewed = new RecentlyViewed(5);

        for (int i = 1; i <= 1_000_000; i++) {
            viewed.view("P" + i);
        }

        assertEquals(5, viewed.size());
        assertEquals(List.of("P1000000", "P999999", "P999998", "P999997", "P999996"), viewed.codes());
    }

    @Test
    void nullCodeIsRejected() {
        RecentlyViewed viewed = new RecentlyViewed(3);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> viewed.view(null));
        assertEquals("Product code is required", e.getMessage());
    }

    @Test
    void capacityBelowOneIsRejected() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new RecentlyViewed(0));
        assertEquals("Capacity must be at least 1", e.getMessage());
    }
}
