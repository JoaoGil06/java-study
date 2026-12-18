// Exercise 16: access probe. Don't change this file.
// The objects are created normally. Each line after the "must NOT compile" comment
// is something that only the payments or the gift cards may do.
import shop.giftcards.GiftCard;
import shop.giftcards.GiftCardPayment;
import shop.payments.CardPayment;
import shop.payments.MbWayPayment;

void main() {
    GiftCard gift = new GiftCard("XMAS-001", new BigDecimal("30.00"));
    CardPayment card = new CardPayment(new BigDecimal("100"), "4111111111111234");
    MbWayPayment mbway = new MbWayPayment(new BigDecimal("40"), "912345678");
    GiftCardPayment giftPayment = new GiftCardPayment(new BigDecimal("12.5"), gift);

    // Each line below must NOT compile:
    card.authorize();
    mbway.authorize();
    giftPayment.authorize();
    card.paid = true;
    gift.balance = BigDecimal.ZERO;
    gift.redeem(new BigDecimal("5"));
    shop.payments.Masking.lastDigits("4111111111111234", 4);
}
