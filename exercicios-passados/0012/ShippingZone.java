import java.math.BigDecimal;

public enum ShippingZone {
    MAINLAND("3.99"), ISLANDS("7.99"), INTERNATIONAL("14.99");

    private final BigDecimal fee;

    ShippingZone(String fee) {
        this.fee = new BigDecimal(fee);
    }

    public BigDecimal fee() {
        return fee;
    }
}