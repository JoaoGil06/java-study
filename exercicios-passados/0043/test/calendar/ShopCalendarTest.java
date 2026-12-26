package calendar;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShopCalendarTest {
    private final ShopCalendar lisbon = new ShopCalendar(ZoneId.of("Europe/Lisbon"));
    private final ShopCalendar tokyo = new ShopCalendar(ZoneId.of("Asia/Tokyo"));

    // Step 1
    @Test
    void inSummerLisbonIsAlreadyOnTheNextDay() {
        assertEquals(LocalDate.of(2026, 8, 1), lisbon.dayOf(Instant.parse("2026-07-31T23:30:00Z")));
    }

    @Test
    void inWinterLisbonIsStillOnTheSameDay() {
        assertEquals(LocalDate.of(2026, 12, 31), lisbon.dayOf(Instant.parse("2026-12-31T23:30:00Z")));
    }

    @Test
    void theZoneIsTheOneOfTheShop() {
        assertEquals(LocalDate.of(2026, 8, 1), tokyo.dayOf(Instant.parse("2026-07-31T16:00:00Z")));
    }

    // Step 2
    @Test
    void ordersOnADayFollowTheClockOfTheShop() {
        Order ninth = new Order("A-9", Instant.parse("2026-07-31T22:59:00Z"));
        Order tenth = new Order("A-10", Instant.parse("2026-07-31T23:30:00Z"));
        Order eleventh = new Order("A-11", Instant.parse("2026-08-01T10:00:00Z"));
        List<Order> orders = List.of(ninth, tenth, eleventh);
        assertEquals(List.of(tenth, eleventh), lisbon.ordersOn(LocalDate.of(2026, 8, 1), orders));
        assertEquals(List.of(), lisbon.ordersOn(LocalDate.of(2026, 8, 2), orders));
    }

    // Step 3
    @Test
    void theFourteenDaysStartOnTheDeliveryDay() {
        assertEquals(LocalDate.of(2026, 8, 17), lisbon.lastReturnDay(Instant.parse("2026-08-03T15:00:00Z")));
    }

    // Step 4
    @Test
    void theWholeLastDayStillCounts() {
        assertTrue(lisbon.canReturn(Instant.parse("2026-08-03T15:00:00Z"), Instant.parse("2026-08-17T22:30:00Z")));
    }

    @Test
    void afterMidnightItIsTooLate() {
        assertFalse(lisbon.canReturn(Instant.parse("2026-08-03T15:00:00Z"), Instant.parse("2026-08-17T23:30:00Z")));
    }

    // Step 5
    @Test
    void aShortMonthRenewsOnItsLastDay() {
        assertEquals(LocalDate.of(2026, 2, 28), lisbon.renewalDay(LocalDate.of(2026, 1, 31), 1));
    }

    @Test
    void aShortMonthDoesNotChangeTheNextOnes() {
        assertEquals(LocalDate.of(2026, 3, 31), lisbon.renewalDay(LocalDate.of(2026, 1, 31), 2));
    }
}
