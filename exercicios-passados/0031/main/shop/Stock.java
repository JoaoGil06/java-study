package shop;

import java.util.HashMap;

/**
 * Units in the warehouse, by SKU.
 */
public class Stock {
    private final HashMap<String, Integer> stock;

    public Stock() {
        this.stock = new HashMap<>();
    }

    // Step 3
    public void receive(String sku, int units) {
        if(sku == null) {
            throw new IllegalArgumentException("SKU is required");
        }

        if(units < 0) {
            throw new IllegalArgumentException("Units must not be negative");
        }

        Integer receivedUnits = stock.getOrDefault(sku, 0);
        stock.put(sku, receivedUnits + units);
    }

    // Step 4
    public int available(String sku) {
        if(sku == null) {
            throw new IllegalArgumentException("SKU is required");
        }
        Integer unitsReceivedPerSku = stock.get(sku);

        if(unitsReceivedPerSku == null) {
            throw new IllegalArgumentException("Unknown SKU: " + sku);
        }

        return unitsReceivedPerSku;
    }
}
