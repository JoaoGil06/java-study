package checkout;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class ReservationTest {
    private final Stock stock = new Stock();

    @BeforeEach
    void tenMugs() {
        stock.add("MUG", 10);
    }

    // Step 1
    @Test
    void worksInATryWithResources() {
        assertInstanceOf(AutoCloseable.class, new Reservation(stock, "MUG", 3));
    }

    @Test
    void closeGivesTheUnitsBack() {
        Reservation reservation = new Reservation(stock, "MUG", 3);
        assertEquals(7, stock.available("MUG"));
        reservation.close();
        assertEquals(10, stock.available("MUG"));
    }

    @Test
    void closeKeepsTheUnitsOfAPaidOrder() {
        Reservation reservation = new Reservation(stock, "MUG", 3);
        reservation.confirm();
        reservation.close();
        assertEquals(7, stock.available("MUG"));
    }

    @Test
    void closingTwiceGivesTheUnitsBackOnce() {
        Reservation reservation = new Reservation(stock, "MUG", 3);
        reservation.close();
        reservation.close();
        assertEquals(10, stock.available("MUG"));
    }
}
