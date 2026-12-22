package shop;

import java.util.HashMap;
import java.util.Map;

// Keeps the cart of each open session, in memory.
// The shop creates one CartSessions when it starts and uses it until it stops.
// Part A: this class has one bug.
public class CartSessions {

    private final Map<String, Cart> carts = new HashMap<>();

    // Returns the cart of this session, creating an empty one the first time.
    public Cart open(String sessionId) {
        requireId(sessionId);
        Cart cart = carts.get(sessionId);
        if (cart == null) {
            cart = new Cart();
            carts.put(sessionId, cart);
        }
        return cart;
    }

    // The session ended (logout, or the order was placed).
    public void close(String sessionId) {
        requireId(sessionId);
        carts.remove(sessionId);
    }

    // How many sessions the shop is keeping in memory.
    public int activeCount() {
        return carts.size();
    }

    private static void requireId(String sessionId) {
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("Session id is required");
        }
    }
}
