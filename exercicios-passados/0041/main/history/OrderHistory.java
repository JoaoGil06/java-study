package history;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/** All the orders of the shop, from the oldest to the most recent. */
public class OrderHistory {
    private final List<Order> orders;

    public OrderHistory(List<Order> orders) {
        this.orders = List.copyOf(orders);
    }

    // Step 1
    public List<String> paidIds() {
       return orders.stream().filter(Order::paid).map(Order::id).toList();
    }

    // Step 2
    public List<OrderSummary> summariesOf(String customerId) {
        List<Order> copyOfOrders = new ArrayList<>(this.orders);

        Comparator<Order> orderById = Comparator.comparing(Order::id);

        List<OrderSummary> orderSummaryByClientReversed = copyOfOrders.stream().filter(order -> order.customerId().equals(customerId)).sorted(orderById).map(order -> new OrderSummary(order.id(), order.total())).toList();

        return orderSummaryByClientReversed;
    }

    // Step 3
    public List<Order> unpaidLargestFirst() {
        List<Order> copyOfOrders = new ArrayList<>(this.orders);

        Comparator<Order> byLargestTotal = (Order orderA, Order orderB) -> orderB.total().compareTo(orderA.total());
        Comparator<Order> orderByCustomerId = Comparator.comparing(Order::customerId);


        return copyOfOrders.stream().filter(order -> !order.paid()).sorted(byLargestTotal.thenComparing(orderByCustomerId)).toList();
    }

    // Step 4
    public Optional<Order> first(Predicate<Order> rule) {
        List<Order> copyOfOrders = new ArrayList<>(this.orders);

        return copyOfOrders.stream().filter(rule).findFirst();

    }
}
