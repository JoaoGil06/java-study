import java.math.BigDecimal;
import java.math.RoundingMode;

public record FixedOff(BigDecimal amount) implements DiscountPolicy {

    public FixedOff {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        amount = amount.setScale(2, RoundingMode.HALF_EVEN);
    }

    @Override
    public BigDecimal discountFor(BigDecimal subtotal) {
        if(subtotal.compareTo(amount) <= 0) {
            return subtotal;
        }

        return amount.setScale(2, RoundingMode.HALF_EVEN);
    }
}