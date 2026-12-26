package backoffice;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderBookTest {
    private final Order paid = new Order("A-1", "C-101", OrderStatus.PAID, new BigDecimal("49.90"));
    private final Order shipped = new Order("A-2", "C-102", OrderStatus.SHIPPED, new BigDecimal("120.00"));
    private final Order cancelled = new Order("A-3", "C-101", OrderStatus.CANCELLED, new BigDecimal("200.00"));
    private final Order exactly100 = new Order("A-4", "C-103", OrderStatus.PAID, new BigDecimal("100.00"));
    private final OrderBook book = new OrderBook(List.of(paid, shipped, cancelled, exactly100));

    // Step 1
    @Test
    void findKeepsTheMatchingOrdersFromOldestToMostRecent() {
        assertEquals(List.of(paid, cancelled), book.find(order -> order.customerId().equals("C-101")));
    }

    @Test
    void findWithoutMatchesIsAnEmptyList() {
        assertEquals(List.of(), book.find(order -> order.customerId().equals("C-999")));
    }

    // Step 2
    @Test
    void onlyPaidOrdersAreToShip() {
        assertEquals(List.of(paid, exactly100), book.toShip());
    }

    // Step 3
    @Test
    void aboveCountsAnyStatus() {
        assertEquals(List.of(shipped, cancelled, exactly100), book.above(new BigDecimal("50")));
    }

    @Test
    void aTotalEqualToTheLimitIsNotAbove() {
        assertEquals(List.of(shipped, cancelled), book.above(new BigDecimal("100")));
    }

    // Step 4
    @Test
    void getReturnsTheOrder() {
        assertEquals(shipped, book.get("A-2"));
    }

    @Test
    void anUnknownOrderSaysWhichOne() {
        OrderNotFoundException e = assertThrows(OrderNotFoundException.class, () -> book.get("A-9"));
        assertEquals("Order A-9 not found", e.getMessage());
    }
}
