package billing;

/** A pretend gateway for Main: refuses C-102. Already done: do not change it. */
public class FakeGateway implements PaymentGateway {
    private boolean open = false;

    @Override
    public void connect() {
        open = true;
    }

    @Override
    public void charge(String customerId) {
        if (customerId.equals("C-102")) {
            throw new IllegalStateException("Card declined");
        }
    }

    @Override
    public void disconnect() {
        open = false;
    }

    public boolean isOpen() {
        return open;
    }
}
