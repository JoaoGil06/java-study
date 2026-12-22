package shop;

import java.util.ArrayList;
import java.util.List;

// The "recently viewed" strip on the product page, for one customer.
public class RecentlyViewed {

    private final int capacity;
    private final List<String> codes = new ArrayList<>(); // most recent first

    public RecentlyViewed(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.capacity = capacity;
    }

    public void view(String productCode) {
        if (productCode == null || productCode.isBlank()) {
            throw new IllegalArgumentException("Product code is required");
        }
        codes.remove(productCode);
        codes.add(0, productCode);
        if (codes.size() > capacity) {
            codes.remove(codes.size() - 1);
        }
    }

    // A snapshot: later views do not change a list already returned.
    public List<String> codes() {
        return List.copyOf(codes);
    }

    public int size() {
        return codes.size();
    }
}
