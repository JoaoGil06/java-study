package shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderAccessTest {

    @Test
    void customerWithSmallIdSeesOwnOrder() {
        Order order = new Order(1L, 42L);
        assertTrue(OrderAccess.canView(order, Long.valueOf("42")));
    }

    @Test
    void customerWithLargeIdSeesOwnOrder() {
        Order order = new Order(5001L, 1042L);
        assertTrue(OrderAccess.canView(order, Long.valueOf("1042")));
    }

    @Test
    void anotherCustomerCannotSeeTheOrder() {
        Order order = new Order(5001L, 1042L);
        assertFalse(OrderAccess.canView(order, Long.valueOf("42")));
    }

    @Test
    void visitorCannotSeeTheOrder() {
        Order order = new Order(5001L, 1042L);
        assertFalse(OrderAccess.canView(order, null));
    }

    @Test
    void visitorCannotSeeAGuestOrder() {
        Order guestOrder = new Order(5002L, null);
        assertFalse(OrderAccess.canView(guestOrder, null));
    }
}
