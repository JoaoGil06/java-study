package shop;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StockTest {

    @Test
    void removesEverySoldOutSku() {
        Stock stock = new Stock();
        stock.set("MUG", 0);
        stock.set("CAP", 4);
        stock.set("SOCKS", 0);
        assertEquals(2, stock.removeSoldOut());
        assertEquals(Map.of("CAP", 4), stock.units());
    }

    @Test
    void keepsWhatIsInStock() {
        Stock stock = new Stock();
        stock.set("CAP", 4);
        assertEquals(0, stock.removeSoldOut());
        assertEquals(Map.of("CAP", 4), stock.units());
    }
}
