package shop.giftcards;

import shop.payments.Payment;

import java.math.BigDecimal;


public class GiftCardPayment extends Payment {
    private final GiftCard giftCard;

    public GiftCardPayment(BigDecimal amount, GiftCard giftCard) {
        super(amount);
        if (giftCard == null) {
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
        return super.summary() + " by gift card " + giftCard.getCode();
    }

    @Override
    public String pay() {
        giftCard.ensureNotBlocked();

        return super.pay();
    }
}
