package billing;

/** A pretend gateway for Main. Already done: do not change it. */
public class FakeGateway implements PaymentGateway {
    @Override
    public void connect() {
    }

    @Override
    public void charge(String customerId) {
        if (customerId.equals("C-102")) {
            throw new CardDeclinedException(customerId, DeclineReason.NO_FUNDS);
        }
        if (customerId.equals("C-103")) {
            throw new CardDeclinedException(customerId, DeclineReason.CARD_EXPIRED);
        }
    }

    @Override
    public void disconnect() {
    }
}
