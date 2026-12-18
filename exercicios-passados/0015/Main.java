import shop.giftcards.GiftCard;
import shop.giftcards.GiftCardPayment;
import shop.payments.CardPayment;
import shop.payments.MbWayPayment;
import shop.payments.Payment;

void main() {
    CardPayment card = new CardPayment(new BigDecimal("100"), "4111111111111234");
    MbWayPayment mbway = new MbWayPayment(new BigDecimal("40"), "912345678");

    GiftCard giftCard = new GiftCard("XMAS-001", new BigDecimal("12.50"));

    GiftCardPayment giftCardPayment = new GiftCardPayment(new BigDecimal("12.50"), giftCard);
    ReceiptPrinter printer = new ReceiptPrinter();

    IO.println(printer.line(card));          // card confirmation screen
    IO.println("--- receipt ---");
    Payment[] payments = { card, mbway, giftCardPayment };
    for (Payment p : payments) {
        IO.println(printer.line(p));
    }
    IO.println("Total fees: " + printer.totalFees(payments));
}
