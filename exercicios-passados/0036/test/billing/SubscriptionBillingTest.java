package billing;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SubscriptionBillingTest {

    /** Writes down every call, and fails for the customers the test chooses. */
    private static class RecordingGateway implements PaymentGateway {
        final List<String> calls = new ArrayList<>();
        final Map<String, RuntimeException> failures = new HashMap<>();

        void decline(String customerId, DeclineReason reason) {
            failures.put(customerId, new CardDeclinedException(customerId, reason));
        }

        @Override public void connect() { calls.add("connect"); }
        @Override public void disconnect() { calls.add("disconnect"); }
        @Override public void charge(String customerId) {
            calls.add(customerId);
            RuntimeException failure = failures.get(customerId);
            if (failure != null) {
                throw failure;
            }
        }
    }

    private final RecordingGateway gateway = new RecordingGateway();
    private final SubscriptionBilling billing = new SubscriptionBilling(gateway);

    @Test
    void chargesEveryone() {
        ChargeReport report = billing.chargeAll(List.of("C-101", "C-102"));
        assertEquals(new ChargeReport(2, List.of(), List.of()), report);
    }

    // Step 2
    @Test
    void noFundsMeansTryAgain() {
        gateway.decline("C-102", DeclineReason.NO_FUNDS);
        ChargeReport report = billing.chargeAll(List.of("C-101", "C-102", "C-103"));
        assertEquals(new ChargeReport(2, List.of("C-102"), List.of()), report);
    }

    @Test
    void expiredOrBlockedNeedsANewCard() {
        gateway.decline("C-101", DeclineReason.CARD_EXPIRED);
        gateway.decline("C-103", DeclineReason.CARD_BLOCKED);
        ChargeReport report = billing.chargeAll(List.of("C-101", "C-102", "C-103"));
        assertEquals(new ChargeReport(1, List.of(), List.of("C-101", "C-103")), report);
    }

    @Test
    void aBugIsNotADeclinedCard() {
        IllegalStateException bug = new IllegalStateException("Not connected");
        gateway.failures.put("C-101", bug);
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> billing.chargeAll(List.of("C-101", "C-102")));
        assertSame(bug, e);
        assertEquals(List.of("connect", "C-101", "disconnect"), gateway.calls);
    }
}
