package shop.shipping;

import java.math.BigDecimal;

public class Shipment {
    private final Parcel parcel;
    private final ShippingMethod method;
    private final BigDecimal cost;
    private ShipmentStatus status;

    public Shipment(Parcel parcel, ShippingMethod method) {
        if(parcel == null) {
            throw new IllegalArgumentException("Parcel is required");
        }

        if(method == null) {
            throw new IllegalArgumentException("Shipping method is required");
        }


        this.parcel = parcel;
        this.method = method;
        this.cost = method.costFor(parcel);
        this.status = ShipmentStatus.CREATED;
    }

    public BigDecimal cost() {
        return cost;
    }

    public ShipmentStatus status() {
        return status;
    }

    public void ship() {
        if(status != ShipmentStatus.CREATED) {
            throw new IllegalStateException("Cannot ship " + parcel.id() + ": status is " + this.status);
        }

        status = ShipmentStatus.SHIPPED;
    }

    public void deliver() {
        if(status != ShipmentStatus.SHIPPED) {
            throw new IllegalStateException("Cannot deliver " + parcel.id() + ": status is " + this.status);
        }

        status = ShipmentStatus.DELIVERED;
    }

    public String summary() {
        return parcel.id() + " | " + method.name() + " | " + cost() + " € | " + status();

    }
}
