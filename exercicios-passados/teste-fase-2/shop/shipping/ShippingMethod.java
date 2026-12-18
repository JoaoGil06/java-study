package shop.shipping;

import java.math.BigDecimal;

public sealed interface ShippingMethod permits Standard, Express, Pickup {
    public String name();
    BigDecimal costFor(Parcel parcel);
    default String quote(Parcel parcel) {
        return name() + " for " + parcel.id() + ": " + costFor(parcel) + " €";
    }
}
