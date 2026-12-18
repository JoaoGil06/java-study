import java.math.BigDecimal;
import java.math.RoundingMode;

public record PercentOff(int percent) implements DiscountPolicy {

    @Override
    public BigDecimal discountFor(BigDecimal subtotal) {
        BigDecimal rate = BigDecimal.valueOf(percent).divide(new BigDecimal("100.00"), 2, RoundingMode.HALF_EVEN);
        return subtotal.multiply(rate).setScale(2, RoundingMode.HALF_EVEN);
    }
}
