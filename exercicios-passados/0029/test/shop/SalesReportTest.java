package shop;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

class SalesReportTest {

    @Test
    void eachPositionIsTheTotalSoFar() {
        assertEquals(List.of(1000L, 3500L, 4499L), SalesReport.runningTotals(List.of(1000, 2500, 999)));
    }

    @Test
    void refundsAreNegative() {
        assertEquals(List.of(1000L, 700L, 1200L), SalesReport.runningTotals(List.of(1000, -300, 500)));
    }

    @Test
    void emptyGivesEmpty() {
        assertEquals(List.of(), SalesReport.runningTotals(List.of()));
    }

    @Test
    void rejectsNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> SalesReport.runningTotals(null));
        assertEquals("Amounts are required", e.getMessage());
    }

    @Test
    void doesNotChangeTheInput() {
        List<Integer> amounts = new ArrayList<>(List.of(100, 200));
        SalesReport.runningTotals(amounts);
        assertEquals(List.of(100, 200), amounts);
    }

    @Test
    void handles200000OrdersInUnderOneSecond() {
        List<Integer> amounts = new ArrayList<>();
        for (int i = 0; i < 200_000; i++) {
            amounts.add(100);
        }
        List<Long> totals = assertTimeoutPreemptively(Duration.ofSeconds(1), () -> SalesReport.runningTotals(amounts));
        assertEquals(200_000, totals.size());
        assertEquals(100L, totals.get(0));
        assertEquals(20_000_000L, totals.get(199_999));
    }
}
