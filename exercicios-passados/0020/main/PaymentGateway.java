import java.math.BigDecimal;

public interface PaymentGateway {

    /** Tries to charge the amount once. Returns true if the charge was accepted. */
    boolean charge(BigDecimal amount);
}
