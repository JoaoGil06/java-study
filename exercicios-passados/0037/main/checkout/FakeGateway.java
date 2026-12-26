package checkout;

/** A pretend gateway for Main. Already done: do not change it. */
public class FakeGateway implements PaymentGateway {
    @Override
    public void charge(String customerId) {
        if (customerId.equals("C-102")) {
            throw new CardDeclinedException(customerId);
        }
    }
}
