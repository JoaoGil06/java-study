import shop.giftcards.GiftCard;
import shop.payments.Payment;

import java.math.BigDecimal;

public class GiftCardPayment extends Payment {
    private GiftCard giftCard;

    public GiftCardPayment(BigDecimal amount, GiftCard giftCard) {
        super(amount);

        if(giftCard == null) {
            throw new IllegalArgumentException("Gift card is required");
        }

        this.giftCard = giftCard;
    }

    @Override
    protected String authorize() {
        giftCard.redeem(amount());

        return "GIFT-" + giftCard.getCode();
    }

    @Override
    public String summary() {
        return super.summary() + " by gift card";
    }

    @Override
    public String label() {
        return "Gift card";
    }

    @Override
    public String printPaymentData() {
        return "gift card " + giftCard.getCode();
    }
}
