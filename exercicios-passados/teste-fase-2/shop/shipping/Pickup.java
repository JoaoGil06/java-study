package shop.shipping;

import java.math.BigDecimal;

public final class Pickup implements ShippingMethod {
    private static final BigDecimal MAX_WEIGHT = new BigDecimal("20.00");
    private static final BigDecimal BASE_COST = new BigDecimal("0.00");

    private final String name;

    public Pickup() {
        this.name = "Pickup";
    }

    @Override
    public String name() {
        return this.name;
    }

    @Override
    public BigDecimal costFor(Parcel parcel) {
        if(parcel.weightKg().compareTo(MAX_WEIGHT) <= 0) {
            return BASE_COST;
        } else {
            throw new IllegalArgumentException("Pickup accepts up to 20 kg: " + parcel.id());
        }

    }
}

