package shop.shipping;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Express implements ShippingMethod {
    private static final BigDecimal BASE_COST = new BigDecimal("7.80");
    private static final BigDecimal INCLUDED_KG = new BigDecimal("2");
    private static final BigDecimal PER_EXTRA_KG = new BigDecimal("2.40");

    private final String name;

    public Express() {
        this.name = "Express";
    }

    @Override
    public String name() {
        return this.name;
    }

    @Override
    public BigDecimal costFor(Parcel parcel) {
        BigDecimal extra = parcel.weightKg().subtract(INCLUDED_KG);
        if (extra.signum() <= 0) {
            return BASE_COST;
        }
        BigDecimal extraKgStarted = extra.setScale(0, RoundingMode.CEILING);
        return BASE_COST.add(PER_EXTRA_KG.multiply(extraKgStarted));
    }
}
