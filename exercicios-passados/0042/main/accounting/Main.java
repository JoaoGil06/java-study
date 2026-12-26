package accounting;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SalesReport report = new SalesReport(List.of(
                new Order("A-1", "C-102", true, new BigDecimal("49.90")),
                new Order("A-2", "C-102", false, new BigDecimal("120.90")),
                new Order("A-3", "C-101", true, new BigDecimal("120.10")),
                new Order("A-4", "C-102", true, new BigDecimal("15.00")),
                new Order("A-5", "C-103", false, new BigDecimal("80.00"))));

        System.out.println("Revenue: " + report.revenue());
        System.out.println("Orders of C-102: " + report.ordersPerCustomer().get("C-102"));
        System.out.println("Customers who paid: " + report.spentPerCustomer().size());

        for (String customerId : List.of("C-101", "C-102", "C-103")) {
            System.out.println("Spent by " + customerId + ": " + report.spentBy(customerId));
        }
    }
}
