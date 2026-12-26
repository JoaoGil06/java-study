package shop;

import java.util.HashMap;
import java.util.Map;

/** Units in the warehouse, by SKU. */
public class Stock {
    private final Map<String, Integer> units = new HashMap<>();

    public void set(String sku, int quantity) {
        units.put(sku, quantity);
    }

    public Map<String, Integer> units() {
        return Map.copyOf(units);
    }

    // Step 2
    public int removeSoldOut() {
        int removed = 0;
        for (String sku : units.keySet()) {
            if (units.get(sku) == 0) {
                units.remove(sku);
                removed++;
            }
        }
        return removed;
    }
}
