package calendar;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

/** Turns moments into days, on the clock of the shop. */
public class ShopCalendar {
    private final ZoneId zone;

    public ShopCalendar(ZoneId zone) {
        this.zone = zone;
    }

    // Step 1
    public LocalDate dayOf(Instant moment) {
        throw new UnsupportedOperationException("Step 1");
    }

    // Step 2
    public List<Order> ordersOn(LocalDate day, List<Order> orders) {
        throw new UnsupportedOperationException("Step 2");
    }

    // Step 3
    public LocalDate lastReturnDay(Instant deliveredAt) {
        throw new UnsupportedOperationException("Step 3");
    }

    // Step 4
    public boolean canReturn(Instant deliveredAt, Instant now) {
        throw new UnsupportedOperationException("Step 4");
    }

    // Step 5
    public LocalDate renewalDay(LocalDate firstPayment, int number) {
        throw new UnsupportedOperationException("Step 5");
    }
}
