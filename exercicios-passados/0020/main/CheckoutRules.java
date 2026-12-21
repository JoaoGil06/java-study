import java.math.BigDecimal;

public class CheckoutRules {

    static final BigDecimal FREE_SHIPPING_FROM = new BigDecimal("50.00");
    static final int MAX_CODE_LENGTH = 12;

    private CheckoutRules() {
    }

    public static boolean isValidCode(String code) {
        return !code.isBlank() && code != null && code.length() <= MAX_CODE_LENGTH;
    }

    public static boolean hasFreeShipping(BigDecimal subtotal, boolean vip, boolean islands) {
        return vip || subtotal.compareTo(FREE_SHIPPING_FROM) >= 0 && !islands;
    }
}
