package billing;

import java.util.List;

/** The result of one run. */
// Step 3
public record ChargeReport(int charged, List<String> toRetry, List<String> needNewCard) {
    public ChargeReport {
        toRetry = List.copyOf(toRetry);
        needNewCard = List.copyOf(needNewCard);
    }

}
