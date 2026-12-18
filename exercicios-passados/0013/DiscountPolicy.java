import java.math.BigDecimal;

public sealed interface DiscountPolicy permits PercentOff, FixedOff, NoDiscount {
    BigDecimal discountFor(BigDecimal subtotal);

    default BigDecimal finalPrice(BigDecimal subtotal) {
        BigDecimal discount = discountFor(subtotal);

        return subtotal.subtract(discount);
    }
}