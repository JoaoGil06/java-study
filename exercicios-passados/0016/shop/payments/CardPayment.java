package shop.payments;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CardPayment extends Payment {
    private static final BigDecimal FEE_RATE = new BigDecimal("0.015");
    private final String cardNumber;

    public CardPayment(BigDecimal amount, String cardNumber) {
        super(amount);
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Card number must have 16 digits");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    protected String authorize() {
        return "CARD-" + Masking.lastDigits(cardNumber, 4);
    }

    @Override
    public BigDecimal fee() {
        return amount().multiply(FEE_RATE).setScale(2, RoundingMode.HALF_EVEN);
    }

    @Override
    public String summary() {
        return super.summary() + " by card ****" + Masking.lastDigits(cardNumber, 4);
    }
}
