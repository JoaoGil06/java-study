package shop;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.add(new OrderLine("MUG", 2, new BigDecimal("8.50")));
        order.add(new OrderLine("CAP", 1, new BigDecimal("12.00")));
        System.out.println("Order total: " + order.total());

        List<String> catalog = List.of("MUG", "CAP", "TSHIRT", "SOCKS", "BAG");
        Page<String> second = new Page<>(catalog, 1, 2);
        System.out.println("Page 1: " + second.items());
        System.out.println("Pages: " + second.totalPages() + ", has next: " + second.hasNext());

        Page<OrderLine> lines = new Page<>(List.of(new OrderLine("MUG", 2, new BigDecimal("8.50"))), 0, 10);
        System.out.println("First line: " + lines.items().get(0).sku());
    }
}
