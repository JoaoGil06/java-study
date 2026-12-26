package shop;

import java.util.ArrayList;
import java.util.List;

/** The lines the customer has chosen, in the order they were added. */
public class Cart {
    private final List<OrderLine> lines = new ArrayList<>();

    public void add(OrderLine line) {
        lines.add(line);
    }

    public List<OrderLine> lines() {
        return List.copyOf(lines);
    }

    // Steps 1 and 3
    public int removeSku(String sku) {
        int removed = 0;
        for (OrderLine line : lines) {
            if (line.sku().equals(sku)) {
                lines.remove(line);
                removed++;
            }
        }
        return removed;
    }
}
