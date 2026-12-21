import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderImportTest {

    @Test
    void cartLinesShouldBeBigDecimalWith2Decimals() {
        String[] lines = {"SOCKS;3;4,50"};
        Cart cart = OrderImport.toCart(lines);

        BigDecimal assertion = new BigDecimal("4.50").setScale(2, RoundingMode.HALF_EVEN);

        assertEquals(assertion, cart.line(0).unitPrice());
    }

    @Test
    void cartLinesShouldSumWhenTheProductsAreTheSame() {
        String[] lines = {"MUG;2;7.50", "mug;1;7.50"};
        Cart cart = OrderImport.toCart(lines);

        int assertion = 3; // Two MUG and 1 mug

        assertEquals(assertion, cart.line(0).quantity());
    }

    @Test
    void rejectsWrongPrices() {
        String[] lines = {"MUG;1;7.50", "LAMP;1;4,5,0"};

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> OrderImport.toCart(lines)
        );

        assertEquals("Invalid price in row 2: 4,5,0", exception.getMessage());
    }

}
