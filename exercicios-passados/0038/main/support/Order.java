package support;

import java.util.Optional;

/** One order. The trackingCode is null until the parcel leaves the warehouse. */
public record Order(String id, String customerId, String trackingCode) {

    // Step 1
    public Optional<String> tracking() {
        return Optional.ofNullable(trackingCode);
    }
}
