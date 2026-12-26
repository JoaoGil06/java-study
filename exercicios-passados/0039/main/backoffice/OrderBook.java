package backoffice;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/** All the orders of the shop, from the oldest to the most recent. */
public class OrderBook {
    private final List<Order> orders;

    public OrderBook(List<Order> orders) {
        this.orders = List.copyOf(orders);
    }

    // Step 1
    public List<Order> find(Predicate<Order> condition) {
        throw new UnsupportedOperationException("TODO: Step 1");
    }

    // Step 2
    public List<Order> toShip() {
        throw new UnsupportedOperationException("TODO: Step 2");
    }

    // Step 3
    public List<Order> above(BigDecimal limit) {
        throw new UnsupportedOperationException("TODO: Step 3");
    }

    // Step 4
    public Order get(String id) {
        return findById(id).get();
    }

    // Done: do not change
    public Optional<Order> findById(String id) {
        for (Order order : orders) {
            if (order.id().equals(id)) {
                return Optional.of(order);
            }
        }
        return Optional.empty();
    }
}
