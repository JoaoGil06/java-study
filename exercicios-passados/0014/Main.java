import shop.giftcards.GiftCard;
import shop.giftcards.GiftCardPayment;
import shop.payments.CardPayment;
import shop.payments.MbWayPayment;
import shop.payments.Payment;

void main() {
    Payment[] payments = {
            new CardPayment(new BigDecimal("100"), "4111111111111234"),
            new MbWayPayment(new BigDecimal("25.5"), "912345678")
    };
    for (Payment p : payments) {
        IO.println(p.summary() + " | fee " + p.fee() + " | paid " + p.isPaid());
        IO.println("ref " + p.pay() + " | paid " + p.isPaid());
    }
    GiftCard card = new GiftCard("XMAS-001", new BigDecimal("30.00"));
    Payment gift = new GiftCardPayment(new BigDecimal("12.5"), card);
    IO.println(gift.summary());
    String ref = gift.pay();
    IO.println("ref " + ref + " | balance " + card.getBalance());

    payments[0].pay();
}
