package checkout;

/** One customer's card was refused. Already done: do not change it. */
public class CardDeclinedException extends RuntimeException {
    public CardDeclinedException(String customerId) {
        super("Card of " + customerId + " declined");
    }
}
