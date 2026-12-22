package shop;

import java.util.ArrayList;
import java.util.List;

// The product ids a customer saved for later, in the order they were added.
public class Wishlist {

    private final List<Integer> productIds = new ArrayList<>();

    // Already correct: a product is saved only once.
    public void add(int productId) {
        if (!productIds.contains(productId)) {
            productIds.add(productId);
        }
    }

    // Part C: this method has one bug.
    public void removeProduct(int productId) {
        for(int i = 0; i < productIds.size(); i++) {
            if(productIds.get(i) == productId) {
                productIds.remove(i);
            }
        }

    }

    public List<Integer> productIds() {
        return List.copyOf(productIds);
    }
}
