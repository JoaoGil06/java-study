package accounting;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** What the accounting team asks at the end of each month. */
public class SalesReport {
    private final List<Order> orders;

    public SalesReport(List<Order> orders) {
        this.orders = List.copyOf(orders);
    }

    // Step 1
    public BigDecimal revenue() {
        throw new UnsupportedOperationException("Step 1");
    }

    // Step 2
    public Map<String, Long> ordersPerCustomer() {
        throw new UnsupportedOperationException("Step 2");
    }

    // Step 3
    public Map<String, BigDecimal> spentPerCustomer() {
        throw new UnsupportedOperationException("Step 3");
    }

    // Step 4
    public BigDecimal spentBy(String customerId) {
        throw new UnsupportedOperationException("Step 4");
    }
}
