public enum OrderStatus {
    PENDING, PAID, SHIPPED, DELIVERED, CANCELLED, RETURNED;

    public boolean canMoveTo(OrderStatus next) {
        return switch(this) {
            case PENDING -> next == PAID || next == CANCELLED;
            case PAID -> next == SHIPPED || next == CANCELLED;
            case SHIPPED -> next == DELIVERED;
            case DELIVERED ->  next == RETURNED;
            case RETURNED, CANCELLED -> false;
        };
    }
}