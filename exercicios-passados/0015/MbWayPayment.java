import shop.payments.Payment;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MbWayPayment extends Payment {
    private static final BigDecimal FEE_RATE = new BigDecimal("0.007");
    private final String phone;

    public MbWayPayment(BigDecimal amount, String phone) {
        super(amount);
        if (phone == null || !phone.matches("9\\d{8}")) {
            throw new IllegalArgumentException("Phone must have 9 digits and start with 9");
        }
        this.phone = phone;
    }


    public String lastThree() {
        return phone.substring(6);
    }

    @Override
    protected String authorize() {
        return "MBWAY-" + phone;
    }

    @Override
    public BigDecimal fee() {
        return amount().multiply(FEE_RATE).setScale(2, RoundingMode.HALF_EVEN);
    }

    @Override
    public String summary() {
        return super.summary() + " by MB WAY";
    }

    @Override
    public String label() {
        return "MB WAY";
    }

    @Override
    public String printPaymentData() {
        return "phone ******" + lastThree();
    }
}
