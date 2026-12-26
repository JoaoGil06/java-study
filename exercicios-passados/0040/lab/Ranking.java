record Order(String id, int priority, BigDecimal total) { }

List<Order> orders = new ArrayList<>(List.of(
        new Order("A-1", 2, new BigDecimal("120.00")),
        new Order("A-2", 1, new BigDecimal("49.90")),
        new Order("A-3", 2, new BigDecimal("200.00"))));

void print() {
    for (Order order : orders) {
        IO.println(order.id() + ": priority " + order.priority() + ", total " + order.total());
    }
}

void main() {
    orders.sort((a, b) -> a.total().compareTo(b.total()));
    print();
}
