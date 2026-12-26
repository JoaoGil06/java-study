package orders;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {
    private static final OrderLine MUG = new OrderLine("MUG", 2);
    private static final OrderLine CAP = new OrderLine("CAP", 1);
    private static final OrderLine SOCKS = new OrderLine("SOCKS", 3);

    @Test
    void keepsItsLinesWhenTheCartIsCleared() {
        List<OrderLine> cart = new ArrayList<>(List.of(MUG, CAP));
        Order order = new Order("A-1", cart);
        cart.clear();
        assertEquals(List.of(MUG, CAP), order.lines());
    }

    @Test
    void laterCartLinesDoNotEnterTheOrder() {
        List<OrderLine> cart = new ArrayList<>(List.of(MUG));
        Order order = new Order("A-1", cart);
        cart.add(CAP);
        assertEquals(List.of(MUG), order.lines());
    }

    @Test
    void linesCannotBeChangedFromOutside() {
        Order order = new Order("A-1", new ArrayList<>(List.of(MUG, CAP)));
        assertThrows(UnsupportedOperationException.class, () -> order.lines().add(SOCKS));
        assertThrows(UnsupportedOperationException.class, () -> order.lines().remove(MUG));
        assertThrows(UnsupportedOperationException.class, () -> order.lines().clear());
    }

    @Test
    void withLineReturnsAnOrderWithTheNewLineAtTheEnd() {
        Order bigger = new Order("A-1", List.of(MUG, CAP)).withLine(SOCKS);
        assertEquals("A-1", bigger.id());
        assertEquals(List.of(MUG, CAP, SOCKS), bigger.lines());
    }

    @Test
    void withLineDoesNotChangeTheOriginal() {
        Order order = new Order("A-1", new ArrayList<>(List.of(MUG)));
        order.withLine(CAP);
        assertEquals(List.of(MUG), order.lines());
    }

    @Test
    void acceptsAnOrderWithoutLines() {
        assertEquals(List.of(), new Order("A-1", List.of()).lines());
    }

    @Test
    void rejectsNullLines() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Order("A-1", null));
        assertEquals("Lines are required", e.getMessage());
    }

    @Test
    void rejectsANullLineInsideTheList() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Order("A-1", Arrays.asList(MUG, null)));
        assertEquals("Line is required", e.getMessage());
    }

    @Test
    void withLineRejectsNull() {
        Order order = new Order("A-1", List.of(MUG));
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> order.withLine(null));
        assertEquals("Line is required", e.getMessage());
    }
}
