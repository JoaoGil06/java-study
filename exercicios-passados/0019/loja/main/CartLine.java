import java.math.BigDecimal;
import java.math.RoundingMode;

// One product in the cart. Buying 3 or more units of the same product
// gives a "pack" discount of 10% on that line.
public record CartLine(String sku, int quantity, BigDecimal unitPrice) {
    private static final int PACK_SIZE = 3;
    private static final BigDecimal PACK_RATE = new BigDecimal("0.10");

    public CartLine withMoreUnits(int moreUnits) {
        return new CartLine(sku, quantity + moreUnits, unitPrice);
    }

    public BigDecimal gross() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public BigDecimal packDiscount() {
        if (quantity < PACK_SIZE) {
            return BigDecimal.ZERO.setScale(2);
        }
        return gross().multiply(PACK_RATE).setScale(2, RoundingMode.HALF_EVEN);
    }

    public BigDecimal total() {
        return gross().subtract(packDiscount());
    }
}
