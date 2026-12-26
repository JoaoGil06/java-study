package billing;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        FakeGateway gateway = new FakeGateway();
        SubscriptionBilling billing = new SubscriptionBilling(gateway);

        ChargeReport report = billing.chargeAll(List.of("C-101", "C-102", "C-103"));

        System.out.println("Charged: " + report.charged());
        System.out.println("Failures: " + report.failures());
        System.out.println("Connection open: " + gateway.isOpen());
    }
}
