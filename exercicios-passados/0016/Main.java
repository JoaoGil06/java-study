// Exercise 16: don't change this file, except to add imports at the top.

import shop.giftcards.GiftCard;
import shop.giftcards.GiftCardPayment;
import shop.payments.CardPayment;
import shop.payments.MbWayPayment;
import shop.payments.Payment;

void main() {
    GiftCard gift = new GiftCard("XMAS-001", new BigDecimal("30.00"));
    Payment[] payments = {
            new CardPayment(new BigDecimal("100"), "4111111111111234"),
            new MbWayPayment(new BigDecimal("40"), "912345678"),
            new GiftCardPayment(new BigDecimal("12.5"), gift)
    };
    for (Payment p : payments) {
        String reference = p.pay();
        IO.println(p.summary() + " | fee " + p.fee() + " | ref " + reference + " | paid " + p.isPaid());
    }
    IO.println("Gift card " + gift.getCode() + " balance: " + gift.getBalance());
    gift.topUp(new BigDecimal("5"));
    IO.println("After top-up: " + gift.getBalance());
}
