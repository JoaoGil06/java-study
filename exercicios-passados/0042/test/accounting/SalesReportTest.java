package accounting;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SalesReportTest {
    private final SalesReport report = new SalesReport(List.of(
            new Order("A-1", "C-102", true, new BigDecimal("49.90")),
            new Order("A-2", "C-102", false, new BigDecimal("120.90")),
            new Order("A-3", "C-101", true, new BigDecimal("120.10")),
            new Order("A-4", "C-102", true, new BigDecimal("15.00")),
            new Order("A-5", "C-103", false, new BigDecimal("80.00"))));
    private final SalesReport nothingPaid = new SalesReport(List.of(
            new Order("A-1", "C-102", false, new BigDecimal("49.90"))));

    // Step 1
    @Test
    void revenueAddsOnlyThePaidOrders() {
        assertEquals(new BigDecimal("185.00"), report.revenue());
    }

    @Test
    void revenueIsZeroWhenNothingWasPaid() {
        assertEquals(BigDecimal.ZERO, nothingPaid.revenue());
    }

    // Step 2
    @Test
    void everyOrderCountsPaidOrNot() {
        assertEquals(Map.of("C-101", 1L, "C-102", 3L, "C-103", 1L), report.ordersPerCustomer());
    }

    // Step 3
    @Test
    void spentAddsThePaidOrdersOfEachCustomer() {
        assertEquals(Map.of(
                "C-101", new BigDecimal("120.10"),
                "C-102", new BigDecimal("64.90")), report.spentPerCustomer());
    }

    @Test
    void nobodyIsInTheMapWhenNothingWasPaid() {
        assertEquals(Map.of(), nothingPaid.spentPerCustomer());
    }

    // Step 4
    @Test
    void spentByGivesTheTotalOfOneCustomer() {
        assertEquals(new BigDecimal("64.90"), report.spentBy("C-102"));
    }

    @Test
    void whoNeverPaidSpentZero() {
        assertEquals(BigDecimal.ZERO, report.spentBy("C-103"));
        assertEquals(BigDecimal.ZERO, report.spentBy("C-999"));
    }
}
