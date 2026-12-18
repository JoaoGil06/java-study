import java.math.BigDecimal;

public abstract class Payment {
    public BigDecimal fee() {
        return new BigDecimal("0.00");
    }
}
