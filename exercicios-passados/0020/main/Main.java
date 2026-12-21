import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println(CheckoutRules.isValidCode("BLACK20"));
        System.out.println(CheckoutRules.hasFreeShipping(new BigDecimal("80.00"), true, true));

        String[] rows = {
            "# marketplace export 2026-12-18",
            "MUG;3;6.75",
            "",
            "TSHIRT;1;19.90",
            "END",
            "this line is a footer, not an order line"
        };
        System.out.println(OrderImport.total(rows));
    }
}
