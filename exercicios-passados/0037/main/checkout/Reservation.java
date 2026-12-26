package checkout;

/** Units that left the stock while the customer pays. */
// Step 1
public class Reservation implements AutoCloseable {
    private final Stock stock;
    private final String sku;
    private final int quantity;
    private boolean isConfirmed;
    private boolean isOpenToReserve;

    public Reservation(Stock stock, String sku, int quantity) {
        stock.take(sku, quantity);
        this.stock = stock;
        this.sku = sku;
        this.quantity = quantity;
        this.isConfirmed = false;
        this.isOpenToReserve = true;
    }

    /** The order is paid: the units are sold. */
    public void confirm() {
        isConfirmed = true;
    }

    @Override
    public void close() {
        if(!isConfirmed && isOpenToReserve) {
            stock.add(sku, quantity);
            isOpenToReserve = false;
        }
    }
}
