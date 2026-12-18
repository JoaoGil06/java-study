import java.math.BigDecimal;

public final class Checkout {

    private Checkout() {
    }

    public static void printReceipt(Cart cart, String promoCode, DiscountPolicy promo) {
        for (int i = 0; i < cart.size(); i++) {
            CartLine line = cart.line(i);
            IO.println(line.sku() + " x" + line.quantity() + " = " + line.total());
        }
        BigDecimal subtotal = cart.subtotal();
        BigDecimal total = promo.finalPrice(subtotal);
        IO.println("Subtotal: " + subtotal);
        IO.println("Promo " + promoCode + ": -" + subtotal.subtract(total));
        IO.println("Total: " + total);
    }
}
