import java.math.BigDecimal;

public class Pricing {
    static final int FREE_SHIPPING_FROM_EUROS = 50;
    static final BigDecimal VAT_RATE = new BigDecimal("0.23");

    static {
        System.out.println("Pricing initialized");
    }

    static BigDecimal withVat(BigDecimal net) {
        return net.add(net.multiply(VAT_RATE));
    }
}
