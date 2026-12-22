package shop;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Customer rita = new Customer("rita@shop.pt", "Rita");
        Object sameRita = new Customer("Rita@Shop.pt", "Rita Silva");
        System.out.println("Same customer: " + rita.equals(sameRita));

        List<Customer> vips = List.of(rita);
        System.out.println("Rita is VIP: " + vips.contains(sameRita));

        Set<Customer> newsletter = new HashSet<>();
        newsletter.add(rita);
        newsletter.add((Customer) sameRita);
        System.out.println("Newsletter size: " + newsletter.size());

        rita.rename("Rita Monteiro");
        System.out.println("Still subscribed after rename: " + newsletter.contains(rita));

        Set<Coupon> active = new HashSet<>();
        active.add(new Coupon("XMAS10", new BigDecimal("10")));
        active.add(new Coupon("XMAS10", new BigDecimal("10.00")));
        System.out.println("Active coupons: " + active.size());
        System.out.println("XMAS10 takes off: " + new Coupon("XMAS10", new BigDecimal("10")).percent() + "%");
    }
}
