package shop;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CartTest {
    private static final OrderLine MUG = new OrderLine("MUG", 2);
    private static final OrderLine OTHER_MUG = new OrderLine("MUG", 1);
    private static final OrderLine CAP = new OrderLine("CAP", 1);
    private static final OrderLine HAT = new OrderLine("HAT", 1);

    private static Cart cartWith(OrderLine... lines) {
        Cart cart = new Cart();
        for (OrderLine line : lines) {
            cart.add(line);
        }
        return cart;
    }

    @Test
    void removesTheMiddleLine() {
        Cart cart = cartWith(MUG, CAP, HAT);
        assertEquals(1, cart.removeSku("CAP"));
        assertEquals(List.of(MUG, HAT), cart.lines());
    }

    @Test
    void removesTheFirstLine() {
        Cart cart = cartWith(MUG, CAP, HAT);
        assertEquals(1, cart.removeSku("MUG"));
        assertEquals(List.of(CAP, HAT), cart.lines());
    }

    @Test
    void removesTheLastLine() {
        Cart cart = cartWith(MUG, CAP, HAT);
        assertEquals(1, cart.removeSku("HAT"));
        assertEquals(List.of(MUG, CAP), cart.lines());
    }

    @Test
    void removesTwoLinesInARow() {
        Cart cart = cartWith(MUG, OTHER_MUG, CAP);
        assertEquals(2, cart.removeSku("MUG"));
        assertEquals(List.of(CAP), cart.lines());
    }

    @Test
    void missingSkuRemovesNothing() {
        Cart cart = cartWith(MUG, CAP);
        assertEquals(0, cart.removeSku("HAT"));
        assertEquals(List.of(MUG, CAP), cart.lines());
    }

    @Test
    void rejectsNullSku() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> cartWith(MUG).removeSku(null));
        assertEquals("SKU is required", e.getMessage());
    }
}
