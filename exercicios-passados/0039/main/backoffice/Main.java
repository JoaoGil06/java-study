package backoffice;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderBook book = new OrderBook(List.of(
                new Order("A-1", "C-101", OrderStatus.PAID, new BigDecimal("49.90")),
                new Order("A-2", "C-102", OrderStatus.SHIPPED, new BigDecimal("120.00")),
                new Order("A-3", "C-101", OrderStatus.CANCELLED, new BigDecimal("200.00")),
                new Order("A-4", "C-103", OrderStatus.PAID, new BigDecimal("100.00"))));

        for (Order order : book.toShip()) {
            System.out.println("To ship: " + order.id());
        }
        for (Order order : book.above(new BigDecimal("100"))) {
            System.out.println("Above 100: " + order.id());
        }
        System.out.println("A-2 is " + book.get("A-2").status());
        try {
            book.get("A-9");
        } catch (OrderNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
