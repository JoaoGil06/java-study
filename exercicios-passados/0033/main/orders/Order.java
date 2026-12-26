package orders;

import java.util.List;

/** A confirmed order. Once created, its lines must never change. */
public record Order(String id, List<OrderLine> lines) {

    // Steps 1, 2 and 5: the order protects its lines

    // Step 3
    public Order withLine(OrderLine line) {
        throw new IllegalStateException("TODO: step 3");
    }
}
