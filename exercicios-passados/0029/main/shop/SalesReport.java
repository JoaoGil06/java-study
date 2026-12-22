package shop;

import java.util.ArrayList;
import java.util.List;

public class SalesReport {

    // Part C
    public static List<Long> runningTotals(List<Integer> amountsInCents) {
        if (amountsInCents == null) {
            throw new IllegalArgumentException("Amounts are required");
        }
        List<Long> totals = new ArrayList<>();
        long sum = 0;

        for (int i = 0; i < amountsInCents.size(); i++) {
            sum += amountsInCents.get(i);

            totals.add(sum);
        }
        return totals;
    }
}
