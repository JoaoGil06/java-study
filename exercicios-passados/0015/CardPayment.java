import shop.payments.Payment;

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

    public String lastFour() {
        return cardNumber.substring(12);
    }

    @Override
    protected String authorize() {
        return "CARD-" + lastFour();
    }

    @Override
    public BigDecimal fee() {
        return amount().multiply(FEE_RATE).setScale(2, RoundingMode.HALF_EVEN);
    }

    @Override
    public String summary() {
        return super.summary() + " by card ****" + lastFour();
    }

    @Override
    public String label() {
        return "Card";
    }

    @Override
    public String printPaymentData() {
        return "card ****" + lastFour();
    }

}
