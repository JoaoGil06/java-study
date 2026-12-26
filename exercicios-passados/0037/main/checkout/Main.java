package checkout;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Stock stock = new Stock();
        stock.add("MUG", 10);
        Checkout checkout = new Checkout(stock, new FakeGateway());

        for (String customerId : List.of("C-101", "C-102", "C-103")) {
            try {
                checkout.placeOrder(customerId, "MUG", 3);
                System.out.println("Paid by " + customerId);
            } catch (CardDeclinedException e) {
                System.out.println(e.getMessage());
            }
            System.out.println("Mugs for sale: " + stock.available("MUG"));
        }
    }
}
