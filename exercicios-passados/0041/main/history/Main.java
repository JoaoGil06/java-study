package history;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderHistory history = new OrderHistory(List.of(
                new Order("A-1", "C-102", true, new BigDecimal("49.90")),
                new Order("A-2", "C-102", false, new BigDecimal("120.90")),
                new Order("A-3", "C-101", false, new BigDecimal("120.10")),
                new Order("A-4", "C-102", true, new BigDecimal("15.00")),
                new Order("A-5", "C-101", false, new BigDecimal("120.90"))));

        System.out.println("Paid: " + history.paidIds());

        for (OrderSummary summary : history.summariesOf("C-102")) {
            System.out.println("C-102: " + summary.id() + " " + summary.total());
        }

        for (Order order : history.unpaidLargestFirst()) {
            System.out.println("Unpaid: " + order.id() + " " + order.total() + " " + order.customerId());
        }

        String id = history.first(order -> order.total().compareTo(new BigDecimal("100")) > 0)
                .map(Order::id)
                .orElse("none");
        System.out.println("First above 100: " + id);
    }
}
