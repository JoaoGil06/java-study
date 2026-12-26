package history;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderHistoryTest {
    private final Order first = new Order("A-1", "C-102", true, new BigDecimal("49.90"));
    private final Order second = new Order("A-2", "C-102", false, new BigDecimal("120.90"));
    private final Order third = new Order("A-3", "C-101", false, new BigDecimal("120.10"));
    private final Order fourth = new Order("A-4", "C-102", true, new BigDecimal("15.00"));
    private final Order fifth = new Order("A-5", "C-101", false, new BigDecimal("120.90"));
    private final OrderHistory history = new OrderHistory(List.of(first, second, third, fourth, fifth));

    // Step 1
    @Test
    void onlyThePaidOrdersAreListed() {
        assertEquals(List.of("A-1", "A-4"), history.paidIds());
    }

    // Step 2
    @Test
    void aCustomerSeesOnlyTheirOwnOrders() {
        assertEquals(List.of(
                new OrderSummary("A-1", new BigDecimal("49.90")),
                new OrderSummary("A-2", new BigDecimal("120.90")),
                new OrderSummary("A-4", new BigDecimal("15.00"))), history.summariesOf("C-102"));
    }

    @Test
    void theCustomerIdMayComeFromOutside() {
        int number = 101;
        assertEquals(List.of(
                new OrderSummary("A-3", new BigDecimal("120.10")),
                new OrderSummary("A-5", new BigDecimal("120.90"))), history.summariesOf("C-" + number));
    }

    @Test
    void aCustomerWithoutOrdersGetsAnEmptyList() {
        assertEquals(List.of(), history.summariesOf("C-999"));
    }

    @Test
    void theTenthOrderStillComesAfterTheNinth() {
        OrderHistory longer = new OrderHistory(List.of(
                new Order("A-9", "C-102", true, new BigDecimal("20.00")),
                new Order("A-10", "C-102", true, new BigDecimal("30.00"))));
        assertEquals(List.of(
                new OrderSummary("A-9", new BigDecimal("20.00")),
                new OrderSummary("A-10", new BigDecimal("30.00"))), longer.summariesOf("C-102"));
    }

    // Step 3
    @Test
    void unpaidGoesByLargestTotalAndThenByCustomer() {
        assertEquals(List.of(fifth, second, third), history.unpaidLargestFirst());
    }

    // Step 4
    @Test
    void theOldestMatchIsReturned() {
        assertEquals(Optional.of(second), history.first(order -> !order.paid()));
    }

    @Test
    void noMatchGivesAnEmptyOptional() {
        assertEquals(Optional.empty(), history.first(order -> order.id().equals("Z-9")));
    }

    @Test
    void theSearchStopsAtTheFirstMatch() {
        List<String> checked = new ArrayList<>();
        history.first(order -> {
            checked.add(order.id());
            return !order.paid();
        });
        assertEquals(List.of("A-1", "A-2"), checked);
    }
}
