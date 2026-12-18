package shop.payments;

import java.math.BigDecimal;

public class MbWayPayment extends Payment {
    private final String phone;

    public MbWayPayment(BigDecimal amount, String phone) {
        super(amount);
        if (phone == null || !phone.matches("9\\d{8}")) {
            throw new IllegalArgumentException("Phone must have 9 digits and start with 9");
        }
        this.phone = phone;
    }

    @Override
    protected String authorize() {
        return "MBWAY-" + phone;
    }

    @Override
    public String summary() {
        return super.summary() + " by MB WAY ******" + Masking.lastDigits(phone, 3);
    }
}
