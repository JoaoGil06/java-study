package support;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderBookTest {
    private final Order first = new Order("A-1", "C-101", "CTT-70");
    private final Order other = new Order("A-2", "C-102", "CTT-77");
    private final Order second = new Order("A-3", "C-101", null);
    private final OrderBook orders = new OrderBook(List.of(first, other, second));

    // Step 2
    @Test
    void theLatestOrderIsTheLastOneInTheList() {
        assertEquals(Optional.of(second), orders.latestOf("C-101"));
    }

    @Test
    void ordersOfOtherCustomersDoNotCount() {
        assertEquals(Optional.of(other), orders.latestOf("C-102"));
    }

    @Test
    void theCustomerIdIsComparedByItsText() {
        assertEquals(Optional.of(other), orders.latestOf(new String("C-102")));
    }

    @Test
    void aCustomerWithoutOrdersGetsAnEmptyOptional() {
        assertEquals(Optional.empty(), orders.latestOf("C-103"));
    }
}
