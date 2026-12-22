package shop;

import java.util.HashMap;
import java.util.Map;

// Units in the warehouse, per SKU.
public class Stock {

    private final Map<String, Integer> quantities = new HashMap<>();

    // Part B: this method has one bug.
    public int available(String sku) {
        if(quantities.get(sku) == null) {
            return 0;
        }

        int quantity = quantities.get(sku);

        return quantity;
    }

    // Already correct (it only fails because of the bug above).
    public void receive(String sku, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        quantities.put(sku, available(sku) + quantity);
    }

    // Part B: write it.
    // threshold comes from a nullable column: null means "no alert configured".
    public boolean isLow(String sku, Integer threshold) {
        return threshold != null && available(sku) < threshold;
    }
}
