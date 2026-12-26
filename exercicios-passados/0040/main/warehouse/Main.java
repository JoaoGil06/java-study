package warehouse;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderBook book = new OrderBook(List.of(
                new Order("A-1", "C-102", 2, new BigDecimal("49.90")),
                new Order("A-2", "C-101", 1, new BigDecimal("120.00")),
                new Order("A-3", "C-102", 2, new BigDecimal("200.00")),
                new Order("A-4", "C-101", 3, new BigDecimal("120.00"))));

        print("By customer", book.sortedBy((a, b) -> a.customerId().compareTo(b.customerId())));
        print("Largest first", book.largestFirst());
        print("Packing queue", book.packingQueue());
        print("All", book.all());
    }

    private static void print(String title, List<Order> orders) {
        String line = title + ":";
        for (Order order : orders) {
            line += " " + order.id();
        }
        System.out.println(line);
    }
}
