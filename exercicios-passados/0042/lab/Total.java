record Order(String id, BigDecimal total) { }

List<Order> orders = List.of(
        new Order("A-1", new BigDecimal("49.90")),
        new Order("A-2", new BigDecimal("120.90")),
        new Order("A-3", new BigDecimal("15.00")));

void main() {
    BigDecimal sum = BigDecimal.ZERO;
    orders.forEach(order -> sum = sum.add(order.total()));
    IO.println(sum);
}
