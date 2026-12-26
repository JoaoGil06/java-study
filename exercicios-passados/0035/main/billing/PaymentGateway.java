package billing;

/** The company that charges the cards. Already done: do not change it. */
public interface PaymentGateway {
    void connect();

    /**
     * Charges one customer.
     * Throws IllegalStateException when the card is refused, with the reason as the message.
     * Throws any other exception when something else went wrong.
     */
    void charge(String customerId);

    void disconnect();
}
