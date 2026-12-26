package shop;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class VariantTest {

    @Test
    void sameSkuAndSizeAreEqual() {
        assertEquals(new Variant("TSHIRT", "M", "T-shirt M"), new Variant("TSHIRT", "M", "Medium T-shirt"));
    }

    @Test
    void anotherSizeIsNotEqual() {
        assertNotEquals(new Variant("TSHIRT", "M", "T-shirt"), new Variant("TSHIRT", "L", "T-shirt"));
    }

    @Test
    void worksAsAMapKey() {
        Map<Variant, Integer> stock = new HashMap<>();
        stock.put(new Variant("TSHIRT", "M", "T-shirt M"), 12);
        assertEquals(12, stock.get(new Variant("TSHIRT", "M", "Medium T-shirt")));
    }

    @Test
    void isStillFoundAfterRelabel() {
        Map<Variant, Integer> stock = new HashMap<>();
        Variant medium = new Variant("TSHIRT", "M", "T-shirt M");
        stock.put(medium, 12);
        medium.relabel("Medium T-shirt");
        assertEquals(12, stock.get(medium));
    }

    @Test
    void isNotEqualToNullOrToAnotherType() {
        Variant medium = new Variant("TSHIRT", "M", "T-shirt M");
        assertNotEquals(medium, null);
        assertNotEquals(medium, "TSHIRT");
    }
}
