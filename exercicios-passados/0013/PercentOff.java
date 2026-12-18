import java.math.BigDecimal;
import java.math.RoundingMode;

public record PercentOff(int percent) implements DiscountPolicy {

    public PercentOff {
        boolean isBetween1And100 = percent >= 1 && percent <= 100;
        if(!isBetween1And100) {
            throw new IllegalArgumentException("Percent must be between 1 and 100");
        }
    }

    @Override
    public BigDecimal discountFor(BigDecimal subtotal) {
        BigDecimal percentInDecimals = BigDecimal.valueOf(percent).divide(new BigDecimal("100.00"), 2, RoundingMode.HALF_EVEN);
        BigDecimal discountValue = subtotal.multiply(percentInDecimals).setScale(2, RoundingMode.HALF_EVEN);

       return discountValue;
    }
}