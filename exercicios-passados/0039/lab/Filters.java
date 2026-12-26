record Order(String id, String status, int total) { }

interface OrderFilter {
    boolean accepts(Order order);
}

class PaidFilter implements OrderFilter {
    @Override
    public boolean accepts(Order order) {
        return order.status().equals("PAID");
    }
}

List<Order> orders = List.of(
        new Order("A-1", "PAID", 50),
        new Order("A-2", "SHIPPED", 120),
        new Order("A-3", "PAID", 200));

void show(OrderFilter filter) {
    for (Order order : orders) {
        if (filter.accepts(order)) {
            IO.println(order.id());
        }
    }
}

void main() {
    show(new PaidFilter());
}
