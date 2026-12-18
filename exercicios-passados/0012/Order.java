public class Order {
    private OrderStatus status;

    public Order() {
        this.status = OrderStatus.PENDING;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void moveTo(OrderStatus next) {
        if(!status.canMoveTo(next)) {
            throw new IllegalStateException("Cannot move from " + status + " to " + next);
        }

        status = next;
    }

}