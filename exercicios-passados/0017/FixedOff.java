import java.math.BigDecimal;

public record FixedOff(BigDecimal amount) implements DiscountPolicy {

    @Override
    public BigDecimal discountFor(BigDecimal subtotal) {
        return amount.min(subtotal);
    }
}
