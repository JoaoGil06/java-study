package shop;

import java.math.BigDecimal;

// A shopping cart. It is mutable: adding items changes this object.
// This class is correct. Do not change it.
public class Cart {

    private int items;
    private BigDecimal total = new BigDecimal("0.00");

    public void addItem(BigDecimal price) {
        items++;
        total = total.add(price);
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
