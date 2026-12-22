import java.math.BigDecimal;

// A shopping cart. It is mutable: adding items changes this object.
// This class is correct. Do not change it.
public class Cart {

    private int items;
    private BigDecimal total = new BigDecimal("0.00");

    // Adds one item with this price.
    public void addItem(BigDecimal price) {
        addItems(1, price);
    }

    // Adds `count` items whose prices add up to `amount`.
    public void addItems(int count, BigDecimal amount) {
        items += count;
        total = total.add(amount);
    }

    // Removes everything: 0 items, total 0.00.
    public void clear() {
        items = 0;
        total = new BigDecimal("0.00");
    }

    public int items() {
        return items;
    }

    public BigDecimal total() {
        return total;
    }

    @Override
    public String toString() {
        return items + (items == 1 ? " item, " : " items, ") + total;
    }
}
