public class ShopConfig {

    static final int MAX_CART_LINES = parseMaxLines(System.getProperty("shop.maxLines"));

    private ShopConfig() {
    }

    static int parseMaxLines(String raw) {
        return Integer.parseInt(raw);
    }
}
