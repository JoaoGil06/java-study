package billing;

import java.util.ArrayList;
import java.util.List;

/** Charges the monthly subscription of every customer. */
public class SubscriptionBilling {
    private final PaymentGateway gateway;

    public SubscriptionBilling(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    // Step 2
    public ChargeReport chargeAll(List<String> customerIds) {
        if (customerIds == null) {
            throw new IllegalArgumentException("Customers are required");
        }
        int charged = 0;
        List<String> toRetry = new ArrayList<>();
        List<String> needNewCard = new ArrayList<>();

        gateway.connect();
        try {
            for (String customerId : customerIds) {
                try {
                    gateway.charge(customerId);
                    charged++;
                } catch(CardDeclinedException e) {
                    if(e.reason() == DeclineReason.NO_FUNDS) {
                        toRetry.add(customerId);
                    }

                    if(e.reason() == DeclineReason.CARD_BLOCKED || e.reason() == DeclineReason.CARD_EXPIRED) {
                        needNewCard.add(customerId);
                    }
                }
            }
        } finally {
            gateway.disconnect();
        }
        return new ChargeReport(charged, toRetry, needNewCard);
    }
}
