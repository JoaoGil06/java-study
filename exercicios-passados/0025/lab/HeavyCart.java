import java.math.BigDecimal;

// A cart that also keeps ~300 KB of product photos for the cart page.
public class HeavyCart {

    private final byte[] photos = new byte[300_000];
    private int items;
    private BigDecimal total = new BigDecimal("0.00");

    public void addItem(BigDecimal price) {
        items++;
        total = total.add(price);
    }

    public void clear() {
        items = 0;
        total = new BigDecimal("0.00");
    }
}
