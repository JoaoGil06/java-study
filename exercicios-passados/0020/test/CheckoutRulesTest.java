import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CheckoutRulesTest {

    @Test
    void acceptsNormalCode() {
        assertTrue(CheckoutRules.isValidCode("BLACK20"));
    }

    @Test
    void acceptsCodeWithExactly12Characters() {
        assertTrue(CheckoutRules.isValidCode("ABCDEFGHIJKL"));
    }

    @Test
    void rejectsCodeWith13Characters() {
        assertFalse(CheckoutRules.isValidCode("ABCDEFGHIJKLM"));
    }

    @Test
    void rejectsBlankCode() {
        assertFalse(CheckoutRules.isValidCode("   "));
    }

    @Test
    void rejectsNullCode() {
        assertFalse(CheckoutRules.isValidCode(null));
    }

    @Test
    void shipsForFreeFrom50OnMainland() {
        assertTrue(CheckoutRules.hasFreeShipping(new BigDecimal("50.00"), false, false));
    }

    @Test
    void chargesShippingBelow50OnMainland() {
        assertFalse(CheckoutRules.hasFreeShipping(new BigDecimal("49.99"), false, false));
    }

    @Test
    void vipShipsForFreeOnMainlandWhateverTheSubtotal() {
        assertTrue(CheckoutRules.hasFreeShipping(new BigDecimal("10.00"), true, false));
    }

    @Test
    void neverShipsForFreeToTheIslands() {
        assertFalse(CheckoutRules.hasFreeShipping(new BigDecimal("80.00"), false, true));
    }

    @Test
    void vipDoesNotShipForFreeToTheIslands() {
        assertFalse(CheckoutRules.hasFreeShipping(new BigDecimal("80.00"), true, true));
    }
}
