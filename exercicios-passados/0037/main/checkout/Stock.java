package checkout;

import java.util.HashMap;
import java.util.Map;

/** How many units of each product are for sale. Already done: do not change it. */
public class Stock {
    private final Map<String, Integer> units = new HashMap<>();

    public int available(String sku) {
        return units.getOrDefault(sku, 0);
    }

    public void add(String sku, int quantity) {
        units.put(sku, available(sku) + quantity);
    }

    /** Throws OutOfStockException, and changes nothing, when there are not enough units. */
    public void take(String sku, int quantity) {
        if (quantity > available(sku)) {
            throw new OutOfStockException(sku, available(sku));
        }
        units.put(sku, available(sku) - quantity);
    }
}
