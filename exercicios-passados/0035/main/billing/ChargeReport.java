package billing;

import java.util.List;

/** The result of one run. Already done: do not change it. */
public record ChargeReport(int charged, List<String> failures) {
    public ChargeReport {
        failures = List.copyOf(failures);
    }
}
