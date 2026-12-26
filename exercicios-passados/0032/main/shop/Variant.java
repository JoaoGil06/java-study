package shop;

import java.util.Objects;

/**
 * One size of a product: T-shirt M, T-shirt L... The label is the text shown on the site and can change.
 */
public class Variant {
    private final String sku;
    private final String size;
    private String label;

    public Variant(String sku, String size, String label) {
        this.sku = sku;
        this.size = size;
        this.label = label;
    }

    public void relabel(String newLabel) {
        this.label = newLabel;
    }

    public String label() {
        return label;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Variant other
                && sku.equals(other.sku)
                && size.equals(other.size);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, size);
    }

}
