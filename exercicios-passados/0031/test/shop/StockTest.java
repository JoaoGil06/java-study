package shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StockTest {

    @Test
    void addsUpWhatArrives() {
        Stock stock = new Stock();
        stock.receive("MUG", 10);
        stock.receive("MUG", 5);
        assertEquals(15, stock.available("MUG"));
    }

    @Test
    void soldOutIsZero() {
        Stock stock = new Stock();
        stock.receive("SOCKS", 0);
        assertEquals(0, stock.available("SOCKS"));
    }

    @Test
    void unknownSkuIsAnError() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Stock().available("HAT"));
        assertEquals("Unknown SKU: HAT", e.getMessage());
    }

    @Test
    void rejectsNullSku() {
        IllegalArgumentException onReceive = assertThrows(IllegalArgumentException.class, () -> new Stock().receive(null, 1));
        assertEquals("SKU is required", onReceive.getMessage());
        IllegalArgumentException onAvailable = assertThrows(IllegalArgumentException.class, () -> new Stock().available(null));
        assertEquals("SKU is required", onAvailable.getMessage());
    }

    @Test
    void rejectsNegativeUnits() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Stock().receive("MUG", -1));
        assertEquals("Units must not be negative", e.getMessage());
    }
}
