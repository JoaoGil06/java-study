import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Payment {
    private final BigDecimal amount;
    private boolean isPaid = false;

    protected Payment(BigDecimal amount) {
        if(amount == null) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        BigDecimal scaled = amount.setScale(2, RoundingMode.HALF_EVEN);

        if(scaled.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.amount = scaled;
    }

    public BigDecimal amount() {
        return this.amount;
    }

    public boolean isPaid() {

        return this.isPaid;
    }

    public final String pay() {
        if(this.isPaid) {
            throw new IllegalStateException("shop.payments.Payment already done");
        }

        String reference = authorize();

        this.isPaid = true;

        return reference;
    }

    protected abstract String authorize();

    public BigDecimal fee() {
        return new BigDecimal("0.00");
    }

    public String summary() {
        return "shop.payments.Payment of " + amount();
    }
}
