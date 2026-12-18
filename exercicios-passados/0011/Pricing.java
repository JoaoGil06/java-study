import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Pricing {
    public static final Money FREE_SHIPPING_THRESHOLD = new Money(new BigDecimal("50.00"), Money.EUR);
    public static final Money SHIPPING_FEE = new Money(new BigDecimal("3.99"), Money.EUR);
    private static final BigDecimal VAT_RATE = new BigDecimal("00.23");

    private Pricing() {} // Ninguém pode fazer new Pricing()

    public static Money shippingFor(Money subtotal) {
        if(subtotal.isAtLeast(FREE_SHIPPING_THRESHOLD)) {
            return Money.ZERO_EUR;
        } else {
            return SHIPPING_FEE;
        }
    }

    public static Money withVat(Money net) {
        BigDecimal vatAmount = net.amount().multiply(VAT_RATE).setScale(2, RoundingMode.HALF_EVEN);

        return net.plus(new Money(vatAmount, net.currency()));
    }




}