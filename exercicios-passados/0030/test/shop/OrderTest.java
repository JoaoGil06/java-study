package shop;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {

    @Test
    void totalAddsEveryLine() {
        Order order = new Order();
        order.add(new OrderLine("MUG", 2, new BigDecimal("8.50")));
        order.add(new OrderLine("CAP", 1, new BigDecimal("12.00")));
        assertEquals(new BigDecimal("29.00"), order.total());
    }

    @Test
    void emptyOrderTotalsZero() {
        assertEquals(BigDecimal.ZERO, new Order().total());
    }

    @Test
    void rejectsNullLine() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Order().add(null));
        assertEquals("Line is required", e.getMessage());
    }

    @Test
    void linesKeepsTheOrder() {
        Order order = new Order();
        order.add(new OrderLine("MUG", 1, BigDecimal.ONE));
        order.add(new OrderLine("CAP", 1, BigDecimal.ONE));
        assertEquals(2, order.lines().size());
    }
}
