import java.math.BigDecimal;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.addItem(new BigDecimal("10.00"));
        cart.addItem(new BigDecimal("15.00"));

        System.out.println("Total with shipping: " + Checkout.totalWithShipping(cart));
        System.out.println("Cart: " + cart);

        Checkout.emptyCart(cart);
        System.out.println("After emptyCart: " + cart);

        BigDecimal[] net = { new BigDecimal("10.00"), new BigDecimal("1.50") };
        BigDecimal[] gross = Checkout.withVat(net);
        System.out.println("Net: " + Arrays.toString(net));
        System.out.println("Gross: " + Arrays.toString(gross));

        Cart guest = new Cart();
        guest.addItem(new BigDecimal("12.50"));
        guest.addItem(new BigDecimal("7.50"));
        Cart rita = new Cart();
        rita.addItem(new BigDecimal("17.50"));

        Checkout.mergeGuestCart(guest, rita);
        System.out.println("Rita: " + rita);
        System.out.println("Guest: " + guest);
    }
}
