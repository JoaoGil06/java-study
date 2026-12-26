package billing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CardDeclinedExceptionTest {
    private final CardDeclinedException declined =
            new CardDeclinedException("C-102", DeclineReason.CARD_EXPIRED);

    // Step 1
    @Test
    void messageSaysWhoAndWhy() {
        assertEquals("Card of C-102 declined: CARD_EXPIRED", declined.getMessage());
    }

    @Test
    void carriesTheCustomerAndTheReason() {
        assertEquals("C-102", declined.customerId());
        assertEquals(DeclineReason.CARD_EXPIRED, declined.reason());
    }
}
