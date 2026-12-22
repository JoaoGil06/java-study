package shop;

// Part A: this class has one bug.
public class OrderAccess {

    // Can the logged-in customer see this order?
    // loggedInCustomerId is null when nobody is logged in.
    public static boolean canView(Order order, Long loggedInCustomerId) {
         return loggedInCustomerId != null && loggedInCustomerId.equals(order.customerId());
    }
}
