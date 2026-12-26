package support;

import java.util.Optional;

/** Answers the customers who ask "where is my order?". */
public class SupportDesk {
    private final OrderBook orders;

    public SupportDesk(OrderBook orders) {
        this.orders = orders;
    }

    // Step 3
    public String reply(String customerId) {
        Optional<Order> latest = orders.latestOf(customerId);
        if (latest.isEmpty()) {
            return "No orders yet";
        }
        Order order = latest.get();
        return "Order " + order.id() + ": " + order.tracking().orElse("not shipped yet");
    }
}
