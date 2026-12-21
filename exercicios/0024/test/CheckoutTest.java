import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CheckoutTest {

    private static BigDecimal eur(String amount) {
        return new BigDecimal(amount);
    }

    private static Cart cartWith(String... prices) {
        Cart cart = new Cart();
        for (String price : prices) {
            cart.addItem(eur(price));
        }
        return cart;
    }

    // Part A

    @Test
    void emptyCartEmptiesTheCartThatWasPassed() {
        Cart cart = cartWith("10.00", "15.00");

        Checkout.emptyCart(cart);

        assertEquals(0, cart.items());
        assertEquals(eur("0.00"), cart.total());
    }

    @Test
    void emptyCartRejectsNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> Checkout.emptyCart(null));

        assertEquals("Cart is required", e.getMessage());
    }

    // Part B

    @Test
    void shippingIsAddedBelow50() {
        assertEquals(eur("28.99"), Checkout.totalWithShipping(cartWith("10.00", "15.00")));
    }

    @Test
    void shippingIsFreeFrom50() {
        assertEquals(eur("50.00"), Checkout.totalWithShipping(cartWith("20.00", "30.00")));
    }

    @Test
    void totalWithShippingDoesNotChangeTheCart() {
        Cart cart = cartWith("10.00", "15.00");

        Checkout.totalWithShipping(cart);

        assertEquals(2, cart.items());
        assertEquals(eur("25.00"), cart.total());
    }

    // Part C

    @Test
    void withVatReturnsGrossPrices() {
        BigDecimal[] gross = Checkout.withVat(new BigDecimal[] { eur("10.00"), eur("1.50") });

        assertArrayEquals(new BigDecimal[] { eur("12.30"), eur("1.84") }, gross);
    }

    @Test
    void withVatDoesNotChangeTheArrayThatWasPassed() {
        BigDecimal[] net = { eur("10.00"), eur("1.50") };

        Checkout.withVat(net);

        assertArrayEquals(new BigDecimal[] { eur("10.00"), eur("1.50") }, net);
    }

    @Test
    void withVatReturnsANewArray() {
        BigDecimal[] net = { eur("10.00") };

        assertNotSame(net, Checkout.withVat(net));
    }

    // Part D

    @Test
    void mergeMovesEverythingIntoTheAccountCart() {
        Cart guest = cartWith("12.50", "7.50");
        Cart account = cartWith("17.50");

        Checkout.mergeGuestCart(guest, account);

        assertEquals(3, account.items());
        assertEquals(eur("37.50"), account.total());
    }

    @Test
    void mergeLeavesTheGuestCartEmpty() {
        Cart guest = cartWith("12.50", "7.50");

        Checkout.mergeGuestCart(guest, cartWith("17.50"));

        assertEquals(0, guest.items());
        assertEquals(eur("0.00"), guest.total());
    }

    @Test
    void mergeRejectsNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> Checkout.mergeGuestCart(null, new Cart()));

        assertEquals("Cart is required", e.getMessage());
    }

    @Test
    void mergeRejectsTheSameCartTwice() {
        Cart cart = cartWith("12.50", "7.50");

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> Checkout.mergeGuestCart(cart, cart));

        assertEquals("Cannot merge a cart into itself", e.getMessage());
    }
}
