package support;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderBook orders = new OrderBook(List.of(
                new Order("A-1", "C-101", "CTT-70"),
                new Order("A-2", "C-102", "CTT-77"),
                new Order("A-3", "C-101", null)));
        SupportDesk desk = new SupportDesk(orders);

        for (String customerId : List.of("C-101", "C-102", "C-103")) {
            System.out.println(customerId + " -> " + desk.reply(customerId));
        }
    }
}
