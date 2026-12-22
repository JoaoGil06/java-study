import java.math.BigDecimal;
import java.math.RoundingMode;

// Parts A, B and C each have one bug. Part D is yours to write.
public class Checkout {

    static final BigDecimal SHIPPING = new BigDecimal("3.99");
    static final BigDecimal FREE_SHIPPING_FROM = new BigDecimal("50.00");
    static final BigDecimal VAT_RATE = new BigDecimal("1.23");

    // Part A
    public static void emptyCart(Cart cart) {
        if (cart == null) {
            throw new IllegalArgumentException("Cart is required");
        }
        cart.clear();
    }

    // Part B
    public static BigDecimal totalWithShipping(Cart cart) {
        BigDecimal total = cart.total();
        if (total.compareTo(FREE_SHIPPING_FROM) < 0) {
            total = total.add(SHIPPING);
        }
        return total;
    }

    // Part C
    public static BigDecimal[] withVat(BigDecimal[] netPrices) {
        BigDecimal[] withVat = new BigDecimal[netPrices.length];
        for (int i = 0; i < netPrices.length; i++) {
            withVat[i] = netPrices[i].multiply(VAT_RATE).setScale(2, RoundingMode.HALF_EVEN);
        }
        return withVat;
    }

    // Part D
    public static void mergeGuestCart(Cart guest, Cart account) {
        // 1. Validar antes de mexer em qualquer coisa
        if (guest == null || account == null) {
            throw new IllegalArgumentException("Cart is required");
        }

        // 2. Recusar o mesmo objeto nos dois parâmetros
        if(guest == account) {
            throw new IllegalArgumentException("Cannot merge a cart into itself");
        }

        // 3. Somar ao account a contagem e o total do guest
        account.addItems(guest.items(), guest.total());

        // 4. Esvaziar o guest
        guest.clear();
    }
}
