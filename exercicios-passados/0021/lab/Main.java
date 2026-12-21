import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("start");
        System.out.println("free from " + Pricing.FREE_SHIPPING_FROM_EUROS);
        System.out.println("vat " + Pricing.VAT_RATE);
        System.out.println(Pricing.withVat(new BigDecimal("10.00")));
    }
}
