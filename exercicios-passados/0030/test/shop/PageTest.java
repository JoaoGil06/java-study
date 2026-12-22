package shop;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PageTest {

    private final List<String> catalog = List.of("MUG", "CAP", "TSHIRT", "SOCKS", "BAG");

    @Test
    void firstPage() {
        assertEquals(List.of("MUG", "CAP"), new Page<>(catalog, 0, 2).items());
    }

    @Test
    void lastPageIsShorter() {
        assertEquals(List.of("BAG"), new Page<>(catalog, 2, 2).items());
    }

    @Test
    void pageAfterTheEndIsEmpty() {
        assertEquals(List.of(), new Page<>(catalog, 3, 2).items());
    }

    @Test
    void totalPagesRoundsUp() {
        assertEquals(3, new Page<>(catalog, 0, 2).totalPages());
    }

    @Test
    void hasNextOnlyBeforeTheLastPage() {
        assertTrue(new Page<>(catalog, 1, 2).hasNext());
        assertFalse(new Page<>(catalog, 2, 2).hasNext());
    }

    @Test
    void worksForAnyType() {
        OrderLine mug = new OrderLine("MUG", 2, new BigDecimal("8.50"));
        Page<OrderLine> page = new Page<>(List.of(mug), 0, 10);
        OrderLine first = page.items().get(0);
        assertEquals("MUG", first.sku());
    }

    @Test
    void rejectsNullItems() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Page<String>(null, 0, 2));
        assertEquals("Items are required", e.getMessage());
    }

    @Test
    void rejectsPageSizeZero() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Page<>(catalog, 0, 0));
        assertEquals("Page size must be at least 1", e.getMessage());
    }

    @Test
    void rejectsNegativePageNumber() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Page<>(catalog, -1, 2));
        assertEquals("Page number must not be negative", e.getMessage());
    }
}
