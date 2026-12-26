package warehouse;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** All the orders of the shop, from the oldest to the most recent. */
public class OrderBook {
    private final List<Order> orders;

    public OrderBook(List<Order> orders) {
        this.orders = List.copyOf(orders);
    }

    // Done: do not change
    public List<Order> all() {
        return orders;
    }

    // Step 1
    public List<Order> sortedBy(Comparator<Order> comparator) {
        List<Order> copiedOrderList = new ArrayList<>(orders);
        copiedOrderList.sort(comparator);

        return copiedOrderList;
    }

    // Step 2
    public List<Order> largestFirst() {
        return this.sortedBy((Order orderA, Order orderB) -> orderB.total().compareTo(orderA.total()));
    }


    // Steps 3 and 4
    public List<Order> packingQueue() {
        Comparator<Order> byPriority = Comparator.comparing(Order::priority);
        Comparator<Order> byLargestTotal = Comparator.comparing(Order::total).reversed();

        return sortedBy(byPriority.thenComparing(byLargestTotal));
    }
}
