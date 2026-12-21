import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CartTest {

    @Test
    void cartShouldSupport20Products() {
        // Arrange
        String[] skus =  {
                "MUG", "TSHIRT", "CAP", "SOCKS", "HOODIE",
                "POSTER", "STICKER", "NOTEBOOK", "PEN", "TOTE",
                "BOTTLE", "KEYCHAIN", "LANYARD", "BEANIE", "SCARF",
                "MOUSEPAD", "PIN", "PATCH", "CANDLE", "COASTER"
        };
        int quantity = 1;
        BigDecimal unitPrice = new BigDecimal("1.00");

        Cart cart = new Cart();

        // Act
        for(int i = 0; i < 20; i++) {
            cart.add(skus[i], quantity, unitPrice);
        }

        // Assertion
        int assertion = 20;

        assertEquals(assertion, cart.size());
    }

    @Test
    void cartShouldSupportAddASameProductEvenWhenIsAlreadyFull() {
        // Arrange
        String[] skus =  {
                "MUG", "TSHIRT", "CAP", "SOCKS", "HOODIE",
                "POSTER", "STICKER", "NOTEBOOK", "PEN", "TOTE",
                "BOTTLE", "KEYCHAIN", "LANYARD", "BEANIE", "SCARF",
                "MOUSEPAD", "PIN", "PATCH", "CANDLE", "COASTER", "MUG"
        };
        int quantity = 1;
        BigDecimal unitPrice = new BigDecimal("1.00");

        Cart cart = new Cart();

        // Act
        for(int i = 0; i < 21; i++) {
            cart.add(skus[i], quantity, unitPrice);
        }

        // Assertion
        int assertionCartSize = 20;
        int assertionMugQuantities = 2;

        assertEquals(assertionCartSize, cart.size());
        assertEquals(assertionMugQuantities, cart.line(0).quantity());
    }

    @Test
    void cartShouldReject21Products() {
        // Arrange
        String[] skus =  {
                "MUG", "TSHIRT", "CAP", "SOCKS", "HOODIE",
                "POSTER", "STICKER", "NOTEBOOK", "PEN", "TOTE",
                "BOTTLE", "KEYCHAIN", "LANYARD", "BEANIE", "SCARF",
                "MOUSEPAD", "PIN", "PATCH", "CANDLE", "COASTER", "UMBRELLA"
        };
        int quantity = 1;
        BigDecimal unitPrice = new BigDecimal("1.00");

        Cart cart = new Cart();

        // Act
        for(int i = 0; i < 20; i++) {
            cart.add(skus[i], quantity, unitPrice);
        }

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> cart.add(skus[20], quantity, unitPrice)
                );

        // Assertion
        assertEquals("Cart is full", exception.getMessage());
        assertEquals(20, cart.size());
    }

}
