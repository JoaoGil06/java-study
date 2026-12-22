package shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StockTest {

    @Test
    void unknownSkuHasNothingAvailable() {
        assertEquals(0, new Stock().available("CAP"));
    }

    @Test
    void receivingAddsToWhatIsThere() {
        Stock stock = new Stock();
        stock.receive("MUG", 3);
        stock.receive("MUG", 2);
        assertEquals(5, stock.available("MUG"));
    }

    @Test
    void receivingZeroIsRejected() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Stock().receive("MUG", 0));
        assertEquals("Quantity must be at least 1", e.getMessage());
    }

    @Test
    void belowTheThresholdIsLow() {
        Stock stock = new Stock();
        stock.receive("MUG", 3);
        assertTrue(stock.isLow("MUG", 5));
    }

    @Test
    void exactlyAtTheThresholdIsNotLow() {
        Stock stock = new Stock();
        stock.receive("MUG", 5);
        assertFalse(stock.isLow("MUG", 5));
    }

    @Test
    void noThresholdConfiguredIsNeverLow() {
        Stock stock = new Stock();
        stock.receive("MUG", 1);
        assertFalse(stock.isLow("MUG", null));
    }

    @Test
    void unknownSkuIsLow() {
        assertTrue(new Stock().isLow("CAP", 1));
    }
}
