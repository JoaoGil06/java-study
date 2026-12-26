package warehouse;

import java.math.BigDecimal;

/** One order. The lower the priority number, the sooner it is packed. */
public record Order(String id, String customerId, int priority, BigDecimal total) {
}
