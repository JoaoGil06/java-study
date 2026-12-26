package calendar;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ShopCalendar calendar = new ShopCalendar(ZoneId.of("Europe/Lisbon"));
        List<Order> orders = List.of(
                new Order("A-9", Instant.parse("2026-07-31T22:59:00Z")),
                new Order("A-10", Instant.parse("2026-07-31T23:30:00Z")),
                new Order("A-11", Instant.parse("2026-08-01T10:00:00Z")));

        System.out.println("Day of A-10: " + calendar.dayOf(orders.get(1).placedAt()));
        for (Order order : calendar.ordersOn(LocalDate.of(2026, 8, 1), orders)) {
            System.out.println("On August 1st: " + order.id());
        }

        Instant deliveredAt = Instant.parse("2026-08-03T15:00:00Z");
        System.out.println("Last return day: " + calendar.lastReturnDay(deliveredAt));
        System.out.println("Late on the last day: " + calendar.canReturn(deliveredAt, Instant.parse("2026-08-17T22:30:00Z")));
        System.out.println("One hour later: " + calendar.canReturn(deliveredAt, Instant.parse("2026-08-17T23:30:00Z")));

        LocalDate firstPayment = LocalDate.of(2026, 1, 31);
        System.out.println("Renewals: " + calendar.renewalDay(firstPayment, 1) + ", " + calendar.renewalDay(firstPayment, 2));
    }
}
