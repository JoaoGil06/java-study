package orders;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<OrderLine> cart = new ArrayList<>();
        cart.add(new OrderLine("MUG", 2));
        cart.add(new OrderLine("CAP", 1));

        Order order = new Order("A-1", cart);
        cart.clear();
        System.out.println("Cart lines: " + cart.size());
        System.out.println("Order lines: " + order.lines().size());

        PriceList priceList = new PriceList();
        priceList.setPrice("MUG", new BigDecimal("8.90"));
        Map<String, BigDecimal> seenByRita = priceList.prices();
        priceList.setPrice("MUG", new BigDecimal("9.90"));
        System.out.println("Price Rita saw: " + seenByRita.get("MUG"));
        System.out.println("Price now: " + priceList.prices().get("MUG"));

        Order bigger = order.withLine(new OrderLine("SOCKS", 3));
        System.out.println("Original order lines: " + order.lines().size());
        System.out.println("New order lines: " + bigger.lines().size());
    }
}
