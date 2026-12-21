import java.math.BigDecimal;

public class PaymentRetry {

    private PaymentRetry() {
    }

    public static int pay(PaymentGateway gateway, BigDecimal amount, int maxAttempts) {
        throw new UnsupportedOperationException("TODO");
    }
}
