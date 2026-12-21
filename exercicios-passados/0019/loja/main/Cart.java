import java.math.BigDecimal;

// The same product never appears in two lines: adding it again
// adds units to the line that already exists.
public class Cart {
    private static final int MAX_LINES = 20;

    private final CartLine[] lines = new CartLine[MAX_LINES];
    private int count = 0;

    public void add(String sku, int quantity, BigDecimal unitPrice) {
        for (int i = 0; i < count; i++) {
            if (lines[i].sku().equals(sku)) {
                lines[i] = lines[i].withMoreUnits(quantity);
                return;
            }
        }
        if (count == MAX_LINES) {
            throw new IllegalStateException("Cart is full");
        }
        lines[count] = new CartLine(sku, quantity, unitPrice);
        count++;
    }

    public int size() {
        return count;
    }

    public CartLine line(int index) {
        return lines[index];
    }

    public BigDecimal subtotal() {
        BigDecimal sum = BigDecimal.ZERO.setScale(2);
        for (int i = 0; i < count; i++) {
            sum = sum.add(lines[i].total());
        }
        return sum;
    }
}
