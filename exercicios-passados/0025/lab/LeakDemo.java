import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

// Simulates visits to the shop: each visit opens a session with a cart,
// buys one item and ends. Run it with no argument (as written) or with "fixed".
public class LeakDemo {

    static final Map<String, HeavyCart> CARTS = new HashMap<>();

    public static void main(String[] args) {
        boolean fixed = args.length > 0 && args[0].equals("fixed");

        for (int visit = 1; visit <= 20_000; visit++) {
            String session = "session-" + visit;
            HeavyCart cart = new HeavyCart();
            CARTS.put(session, cart);
            cart.addItem(new BigDecimal("19.90"));

            // the visit ends
            if (fixed) {
                CARTS.remove(session);
            } else {
                CARTS.get(session).clear();
            }

            if (visit % 20 == 0) {
                System.out.println("visits: " + visit + ", carts kept: " + CARTS.size());
            }
        }
        System.out.println("done");
    }
}
