void main() {
    Order order = new Order();
    IO.println("Start: " + order.getStatus());
    order.moveTo(OrderStatus.PAID);
    order.moveTo(OrderStatus.SHIPPED);
    IO.println("Now: " + order.getStatus());
    IO.println("PENDING -> CANCELLED? " + OrderStatus.PENDING.canMoveTo(OrderStatus.CANCELLED));
    IO.println("SHIPPED -> CANCELLED? " + OrderStatus.SHIPPED.canMoveTo(OrderStatus.CANCELLED));
    IO.println("DELIVERED -> PAID? " + OrderStatus.DELIVERED.canMoveTo(OrderStatus.PAID));
    ShippingZone zone = ShippingZone.valueOf("ISLANDS");
    IO.println("Fee to " + zone + ": " + zone.fee());
    IO.println("DELIVERED -> RETURNED? " + OrderStatus.DELIVERED.canMoveTo(OrderStatus.RETURNED));
    IO.println("Zones: " + ShippingZone.values().length);
    order.moveTo(OrderStatus.PENDING);
}