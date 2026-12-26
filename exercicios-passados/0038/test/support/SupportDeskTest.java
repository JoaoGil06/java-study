package support;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SupportDeskTest {
    private final SupportDesk desk = new SupportDesk(new OrderBook(List.of(
            new Order("A-1", "C-101", "CTT-70"),
            new Order("A-2", "C-102", "CTT-77"),
            new Order("A-3", "C-101", null))));

    // Step 3
    @Test
    void aShippedOrderShowsTheTrackingCode() {
        assertEquals("Order A-2: CTT-77", desk.reply("C-102"));
    }

    @Test
    void anOrderInTheWarehouseIsNotShippedYet() {
        assertEquals("Order A-3: not shipped yet", desk.reply("C-101"));
    }

    @Test
    void aCustomerWithoutOrdersGetsAnAnswerToo() {
        assertEquals("No orders yet", desk.reply("C-103"));
    }
}
