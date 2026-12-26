package backoffice;

import java.math.BigDecimal;

public record Order(String id, String customerId, OrderStatus status, BigDecimal total) {
}
