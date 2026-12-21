import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentRetryTest {

    private static final BigDecimal AMOUNT = new BigDecimal("41.72");

    @Test
    void succeedsAtTheFirstAttempt() {
        ScriptedGateway gateway = new ScriptedGateway(new boolean[]{true});

        assertEquals(1, PaymentRetry.pay(gateway, AMOUNT, 3));
        assertEquals(1, gateway.calls());
    }

    // Write your tests here.
}
