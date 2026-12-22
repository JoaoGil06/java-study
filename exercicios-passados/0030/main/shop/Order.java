package shop;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Written before generics existed (Java 1.4 style).
 */
public class Order {

    // Part A
    private final List<OrderLine> lines = new ArrayList<>();

    public void add(OrderLine line) {
        if (line == null) {
            throw new IllegalArgumentException("Line is required");
        }
        lines.add(line);
    }

    // Part A
    public List<OrderLine> lines() {
        return lines;
    }

    // Part A
    public BigDecimal total() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderLine o : lines) {
            total = total.add(o.total());
        }
        return total;
    }
}
