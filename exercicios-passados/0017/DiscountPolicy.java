import java.math.BigDecimal;

public sealed interface DiscountPolicy permits PercentOff, FixedOff {

    BigDecimal discountFor(BigDecimal subtotal);

    default BigDecimal finalPrice(BigDecimal subtotal) {
        return subtotal.subtract(discountFor(subtotal));
    }
}
