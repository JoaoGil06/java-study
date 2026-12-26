record Order(String id, boolean paid) { }

List<Order> orders = List.of(
        new Order("A-1", false),
        new Order("A-2", true),
        new Order("A-3", true),
        new Order("A-4", false));

boolean isPaid(Order order) {
    IO.println("filter " + order.id());
    return order.paid();
}

String idOf(Order order) {
    IO.println("map    " + order.id());
    return order.id();
}

void main() {
    orders.stream()
            .filter(order -> isPaid(order))
            .map(order -> idOf(order));
    IO.println("done");
}
