import shop.payments.Payment;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CardPayment extends Payment {
    private final String cardNumber;

    public CardPayment(BigDecimal amount, String cardNumber) {
        super(amount);

        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Card number must have 16 digits");
        }

        this.cardNumber = cardNumber;
    }

    private String lastFourChars() {
        return cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    protected String authorize() {
        return "CARD-" + lastFourChars();
    }

    @Override
    public BigDecimal fee() {
        BigDecimal feeValue = new BigDecimal("1.50");

        return amount().multiply(feeValue).divide(new BigDecimal("100.00"), 2, RoundingMode.HALF_EVEN);
    }

    @Override
    public String summary() {

        return super.summary() + " by card ****" + lastFourChars();
    }


}
