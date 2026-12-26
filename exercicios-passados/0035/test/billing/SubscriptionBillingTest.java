package billing;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SubscriptionBillingTest {

    /** Writes down every call, and fails where the test asks it to. */
    private static class RecordingGateway implements PaymentGateway {
        final List<String> calls = new ArrayList<>();
        String failsOn = "";
        RuntimeException failure;

        void failOn(String step, RuntimeException failure) {
            this.failsOn = step;
            this.failure = failure;
        }

        private void call(String step) {
            calls.add(step);
            if (step.equals(failsOn)) {
                throw failure;
            }
        }

        @Override public void connect() { call("connect"); }
        @Override public void charge(String customerId) { call(customerId); }
        @Override public void disconnect() { call("disconnect"); }
    }

    private final RecordingGateway gateway = new RecordingGateway();
    private final SubscriptionBilling billing = new SubscriptionBilling(gateway);

    @Test
    void chargesEveryone() {
        ChargeReport report = billing.chargeAll(List.of("C-101", "C-102"));
        assertEquals(new ChargeReport(2, List.of()), report);
        assertEquals(List.of("connect", "C-101", "C-102", "disconnect"), gateway.calls);
    }

    @Test
    void emptyListChargesNobody() {
        assertEquals(new ChargeReport(0, List.of()), billing.chargeAll(List.of()));
        assertEquals(List.of("connect", "disconnect"), gateway.calls);
    }

    // Step 1
    @Test
    void oneRefusedCardDoesNotStopTheOthers() {
        gateway.failOn("C-102", new IllegalStateException("Card declined"));
        ChargeReport report = billing.chargeAll(List.of("C-101", "C-102", "C-103"));
        assertEquals(new ChargeReport(2, List.of("C-102: Card declined")), report);
        assertEquals(List.of("connect", "C-101", "C-102", "C-103", "disconnect"), gateway.calls);
    }

    @Test
    void onlyCustomerIsRefused() {
        gateway.failOn("C-101", new IllegalStateException("Card expired"));
        ChargeReport report = billing.chargeAll(List.of("C-101"));
        assertEquals(new ChargeReport(0, List.of("C-101: Card expired")), report);
    }

    // Step 2
    @Test
    void disconnectsWhenTheRunBlowsUp() {
        RuntimeException lost = new RuntimeException("Connection lost");
        gateway.failOn("C-102", lost);
        RuntimeException e = assertThrows(RuntimeException.class,
                () -> billing.chargeAll(List.of("C-101", "C-102", "C-103")));
        assertSame(lost, e);
        assertEquals(List.of("connect", "C-101", "C-102", "disconnect"), gateway.calls);
    }

    @Test
    void doesNotDisconnectWhenConnectFails() {
        RuntimeException refused = new RuntimeException("Connection refused");
        gateway.failOn("connect", refused);
        RuntimeException e = assertThrows(RuntimeException.class, () -> billing.chargeAll(List.of("C-101")));
        assertSame(refused, e);
        assertEquals(List.of("connect"), gateway.calls);
    }

    // Step 3
    @Test
    void rejectsNullListBeforeConnecting() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> billing.chargeAll(null));
        assertEquals("Customers are required", e.getMessage());
        assertEquals(List.of(), gateway.calls);
    }
}
