import shop.payments.Payment;

public class ReceiptPrinter {
    public String line(Payment p) {
        return "shop.payments.Payment | fee " + p.fee();
    }
}
