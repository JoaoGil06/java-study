package billing;

/** The company that charges the cards. Already done: do not change it. */
public interface PaymentGateway {
    void connect();

    /**
     * Charges one customer.
     * Throws CardDeclinedException when the card is refused.
     * Throws any other exception when something else went wrong.
     */
    void charge(String customerId);

    void disconnect();
}
