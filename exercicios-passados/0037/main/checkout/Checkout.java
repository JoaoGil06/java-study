package checkout;

/** Turns a cart into a paid order. */
public class Checkout {
    private final Stock stock;
    private final PaymentGateway gateway;

    public Checkout(Stock stock, PaymentGateway gateway) {
        this.stock = stock;
        this.gateway = gateway;
    }

    // Step 2
    public void placeOrder(String customerId, String sku, int quantity) {
        try (Reservation reservation = new Reservation(stock, sku, quantity)){
            gateway.charge(customerId);
            reservation.confirm();
        }


    }
}
