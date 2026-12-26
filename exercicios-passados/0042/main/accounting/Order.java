package accounting;

import java.math.BigDecimal;

public record Order(String id, String customerId, boolean paid, BigDecimal total) {
}
