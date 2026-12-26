package history;

import java.math.BigDecimal;

/** The part of an order that the app shows in a list. */
public record OrderSummary(String id, BigDecimal total) {
}
