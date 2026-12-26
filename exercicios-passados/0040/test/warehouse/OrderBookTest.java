package warehouse;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderBookTest {
    private final Order first = new Order("A-1", "C-102", 2, new BigDecimal("49.90"));
    private final Order second = new Order("A-2", "C-101", 1, new BigDecimal("120.00"));
    private final Order third = new Order("A-3", "C-102", 2, new BigDecimal("200.00"));
    private final Order fourth = new Order("A-4", "C-101", 3, new BigDecimal("120.00"));
    private final OrderBook book = new OrderBook(List.of(first, second, third, fourth));

    // Step 1
    @Test
    void sortedByUsesTheGivenOrderAndKeepsTies() {
        assertEquals(List.of(second, fourth, first, third),
                book.sortedBy((a, b) -> a.customerId().compareTo(b.customerId())));
    }

    @Test
    void sortingDoesNotChangeTheBook() {
        book.sortedBy((a, b) -> b.id().compareTo(a.id()));
        assertEquals(List.of(first, second, third, fourth), book.all());
    }

    // Step 2
    @Test
    void largestTotalComesFirstAndTiesKeepTheirOrder() {
        assertEquals(List.of(third, second, fourth, first), book.largestFirst());
    }

    @Test
    void aFewCentsAreEnoughToComeFirst() {
        Order cheaper = new Order("D-1", "C-101", 1, new BigDecimal("120.10"));
        Order dearer = new Order("D-2", "C-102", 1, new BigDecimal("120.90"));
        assertEquals(List.of(dearer, cheaper), new OrderBook(List.of(cheaper, dearer)).largestFirst());
    }

    // Step 3
    @Test
    void aFewCentsAlsoBreakTheTieInTheQueue() {
        Order cheaper = new Order("D-1", "C-101", 1, new BigDecimal("120.10"));
        Order dearer = new Order("D-2", "C-102", 1, new BigDecimal("120.90"));
        assertEquals(List.of(dearer, cheaper), new OrderBook(List.of(cheaper, dearer)).packingQueue());
    }

    @Test
    void theQueueGoesByPriorityAndThenByLargestTotal() {
        assertEquals(List.of(second, third, first, fourth), book.packingQueue());
    }

    // Step 4
    @Test
    void extremePrioritiesStayInOrder() {
        Order urgent = new Order("B-1", "C-101", -1, new BigDecimal("10.00"));
        Order noPriority = new Order("B-2", "C-102", Integer.MAX_VALUE, new BigDecimal("10.00"));
        assertEquals(List.of(urgent, noPriority), new OrderBook(List.of(urgent, noPriority)).packingQueue());
        assertEquals(List.of(urgent, noPriority), new OrderBook(List.of(noPriority, urgent)).packingQueue());
    }
}
