package checkout;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CheckoutTest {

    /** Writes down who was charged, and fails when the test asks for it. */
    private static class RecordingGateway implements PaymentGateway {
        final List<String> charged = new ArrayList<>();
        RuntimeException failure;

        @Override public void charge(String customerId) {
            if (failure != null) {
                throw failure;
            }
            charged.add(customerId);
        }
    }

    private final Stock stock = new Stock();
    private final RecordingGateway gateway = new RecordingGateway();
    private final Checkout checkout = new Checkout(stock, gateway);

    @BeforeEach
    void tenMugs() {
        stock.add("MUG", 10);
    }

    // Step 2
    @Test
    void aPaidOrderTakesTheUnits() {
        checkout.placeOrder("C-101", "MUG", 3);
        assertEquals(7, stock.available("MUG"));
        assertEquals(List.of("C-101"), gateway.charged);
    }

    @Test
    void aDeclinedCardGivesTheUnitsBack() {
        gateway.failure = new CardDeclinedException("C-102");
        CardDeclinedException e = assertThrows(CardDeclinedException.class,
                () -> checkout.placeOrder("C-102", "MUG", 3));
        assertSame(gateway.failure, e);
        assertEquals(10, stock.available("MUG"));
    }

    @Test
    void anyOtherFailureGivesTheUnitsBack() {
        gateway.failure = new IllegalStateException("Gateway is down");
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> checkout.placeOrder("C-102", "MUG", 3));
        assertSame(gateway.failure, e);
        assertEquals(10, stock.available("MUG"));
    }

    @Test
    void withoutStockNobodyIsCharged() {
        assertThrows(OutOfStockException.class, () -> checkout.placeOrder("C-101", "MUG", 11));
        assertEquals(10, stock.available("MUG"));
        assertEquals(List.of(), gateway.charged);
    }
}
