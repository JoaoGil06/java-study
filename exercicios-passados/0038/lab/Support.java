record Order(String id, String status) { }

Map<String, Order> orders = Map.of(
        "A-1", new Order("A-1", "SHIPPED"),
        "A-2", new Order("A-2", "PAID"));

Order findById(String id) {
    return orders.get(id);
}

void main() {
    IO.println(findById("A-1").status());
    IO.println(findById("A-9").status());
}
