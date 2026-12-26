package orders;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/** The current prices of the shop, by SKU. Prices change during the day. */
public class PriceList {
    private final Map<String, BigDecimal> prices = new HashMap<>();

    public void setPrice(String sku, BigDecimal price) {
        prices.put(sku, price);
    }

    // Step 4
    public Map<String, BigDecimal> prices() {
        return prices;
    }
}
