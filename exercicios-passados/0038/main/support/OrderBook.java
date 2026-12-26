package support;

import java.util.List;
import java.util.Optional;

/** All the orders of the shop, from the oldest to the most recent. */
public class OrderBook {
    private final List<Order> orders;

    public OrderBook(List<Order> orders) {
        this.orders = List.copyOf(orders);
    }

    // Step 2
    public Optional<Order> latestOf(String customerId) {
        Order latest = null;
        for (Order order : orders) {
            if (order.customerId().equals(customerId)) {
                latest = order;
            }
        }
        return Optional.ofNullable(latest);
    }
}
