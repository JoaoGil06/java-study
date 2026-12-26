package billing;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CardDeclinedException declined = new CardDeclinedException("C-102", DeclineReason.NO_FUNDS);
        System.out.println(declined.getMessage());

        SubscriptionBilling billing = new SubscriptionBilling(new FakeGateway());
        ChargeReport report = billing.chargeAll(List.of("C-101", "C-102", "C-103"));

        System.out.println("Charged: " + report.charged());
        System.out.println("Try again: " + report.toRetry());
        System.out.println("Need a new card: " + report.needNewCard());
    }
}
