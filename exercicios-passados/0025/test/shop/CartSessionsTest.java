package shop;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CartSessionsTest {

    @Test
    void openTwiceGivesTheSameCart() {
        CartSessions sessions = new CartSessions();

        Cart first = sessions.open("rita-1");
        Cart second = sessions.open("rita-1");

        assertSame(first, second);
        assertEquals(1, sessions.activeCount());
    }

    @Test
    void closeForgetsTheSession() {
        CartSessions sessions = new CartSessions();
        sessions.open("rita-1").addItem(new BigDecimal("19.90"));
        sessions.open("joao-7");

        sessions.close("rita-1");

        assertEquals(1, sessions.activeCount());
    }

    @Test
    void openAfterCloseGivesANewEmptyCart() {
        CartSessions sessions = new CartSessions();
        Cart old = sessions.open("rita-1");
        old.addItem(new BigDecimal("19.90"));

        sessions.close("rita-1");
        Cart fresh = sessions.open("rita-1");

        assertNotSame(old, fresh);
        assertEquals("0 items, 0.00", fresh.toString());
    }

    @Test
    void aThousandVisitsLeaveNothingBehind() {
        CartSessions sessions = new CartSessions();

        for (int visit = 1; visit <= 1000; visit++) {
            String id = "session-" + visit;
            sessions.open(id).addItem(new BigDecimal("1.00"));
            sessions.close(id);
        }

        assertEquals(0, sessions.activeCount());
    }

    @Test
    void closingAnUnknownSessionDoesNothing() {
        CartSessions sessions = new CartSessions();
        sessions.open("rita-1");

        assertDoesNotThrow(() -> sessions.close("nobody"));
        assertEquals(1, sessions.activeCount());
    }

    @Test
    void blankSessionIdIsRejected() {
        CartSessions sessions = new CartSessions();

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> sessions.close("  "));
        assertEquals("Session id is required", e.getMessage());
    }
}
