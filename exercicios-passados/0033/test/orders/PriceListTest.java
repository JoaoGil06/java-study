package orders;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceListTest {
    private static final BigDecimal OLD = new BigDecimal("8.90");
    private static final BigDecimal NEW = new BigDecimal("9.90");

    @Test
    void readsTheCurrentPrice() {
        PriceList list = new PriceList();
        list.setPrice("MUG", OLD);
        list.setPrice("MUG", NEW);
        assertEquals(NEW, list.prices().get("MUG"));
    }

    @Test
    void pricesAlreadyReadDoNotChange() {
        PriceList list = new PriceList();
        list.setPrice("MUG", OLD);
        Map<String, BigDecimal> seen = list.prices();
        list.setPrice("MUG", NEW);
        assertEquals(OLD, seen.get("MUG"));
    }

    @Test
    void pricesCannotBeChangedFromOutside() {
        PriceList list = new PriceList();
        list.setPrice("MUG", OLD);
        assertThrows(UnsupportedOperationException.class, () -> list.prices().put("MUG", BigDecimal.ZERO));
        assertEquals(OLD, list.prices().get("MUG"));
    }
}
