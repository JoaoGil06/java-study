package checkout;

/** There are not enough units. Already done: do not change it. */
public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String sku, int available) {
        super("Only " + available + " left of " + sku);
    }
}
