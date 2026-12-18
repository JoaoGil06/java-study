import java.math.BigDecimal;

public record NoDiscount() implements DiscountPolicy {

    public BigDecimal discountFor(BigDecimal subtotal) {
        return new BigDecimal("0.00");
    }
}
