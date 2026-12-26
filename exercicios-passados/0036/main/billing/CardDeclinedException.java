package billing;

/** One customer's card was refused. */
public class CardDeclinedException extends RuntimeException {
    private final String customerId;
    private final DeclineReason reason;

    // Step 1
    public CardDeclinedException(String customerId, DeclineReason reason) {
        super("Card of " + customerId + " declined: " + reason);
        this.customerId = customerId;
        this.reason = reason;
    }

    public String customerId() {
        return customerId;
    }

    public DeclineReason reason() {
        return reason;
    }
}
