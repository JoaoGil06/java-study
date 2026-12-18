import shop.payments.Payment;

import java.math.BigDecimal;

public class ReceiptPrinter {

    public String line(Payment p) {
        return p.label() + " | " + p.amount() + " | fee " + p.fee() + " | " + p.printPaymentData();
    }

    public BigDecimal totalFees(Payment[] payments) {
        BigDecimal total = new BigDecimal("0.00");
        for (Payment p : payments) {
            total = total.add(p.fee());
        }
        return total;
    }
}
