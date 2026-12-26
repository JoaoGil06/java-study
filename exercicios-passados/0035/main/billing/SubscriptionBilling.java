package billing;

import java.util.ArrayList;
import java.util.List;

/** Charges the monthly subscription of every customer. */
public class SubscriptionBilling {
    private final PaymentGateway gateway;

    public SubscriptionBilling(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    // Steps 1, 2 and 3
    public ChargeReport chargeAll(List<String> customerIds) {
        int charged = 0;
        List<String> failures = new ArrayList<>();

        if(customerIds == null) {
            throw new IllegalArgumentException("Customers are required");
        }
        gateway.connect();
        
        try {
            for (String customerId : customerIds) {
                try {
                    gateway.charge(customerId);
                    charged++;
                } catch (IllegalStateException exception) {
                    failures.add(customerId + ": " + exception.getMessage());
                }

            }

        }  finally {
            gateway.disconnect();
        }

        return new ChargeReport(charged, failures);

    }
}
