import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Payment {
    private final BigDecimal amount;
    private boolean paid;

    protected Payment(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        BigDecimal scaled = amount.setScale(2, RoundingMode.HALF_EVEN);
        if (scaled.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount = scaled;
    }

    public String label() {
        return "shop.payments.Payment";
    }

    public BigDecimal amount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public final String pay() {
        if (paid) {
            throw new IllegalStateException("shop.payments.Payment already done");
        }
        String reference = authorize();
        paid = true;
        return reference;
    }

    protected abstract String authorize();

    public BigDecimal fee() {
        return new BigDecimal("0.00");
    }

    public String summary() {
        return "shop.payments.Payment of " + amount;
    }

    public String printPaymentData() {
        return "-";
    }
}
