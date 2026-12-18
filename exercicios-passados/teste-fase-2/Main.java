import shop.shipping.*;

void main() {
    ShippingMethod standard = new Standard();
    ShippingMethod express = new Express();
    ShippingMethod pickup = new Pickup();

    Parcel book = new Parcel("P-1", new BigDecimal("0.8"));
    Parcel tv = new Parcel("P-2", new BigDecimal("12.3"));

    IO.println(standard.quote(book));
    IO.println(express.quote(tv));
    IO.println(pickup.quote(tv));

    Shipment shipment = new Shipment(tv, standard);
    shipment.ship();
    shipment.deliver();
    IO.println(shipment.summary());
    IO.println(shipment.status() == ShipmentStatus.DELIVERED);

    try {
        shipment.ship();
    } catch (IllegalStateException e) {
        IO.println(e.getMessage());
    }

    try {
        new Parcel("  ", new BigDecimal("1"));
    } catch (IllegalArgumentException e) {
        IO.println(e.getMessage());
    }

    Parcel sofa = new Parcel("P-3", new BigDecimal("20.0004"));
    IO.println(new Shipment(sofa, pickup).summary());

    Parcel piano = new Parcel("P-4", new BigDecimal("20.0005"));
    try {
        new Shipment(piano, pickup);
    } catch (IllegalArgumentException e) {
        IO.println(e.getMessage());
    }

    IO.println(book.equals(new Parcel("P-1", new BigDecimal("0.800"))));
}