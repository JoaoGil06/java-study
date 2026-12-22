package shop;

/**
 * A list of SKUs that grows by itself, built on a plain array.
 * Rule of this exercise: no java.util collections inside this class.
 */
public class SkuList {

    private String[] items = new String[2];
    private int size;

    // Part A
    public void add(String sku) {
        if (sku == null) {
            throw new IllegalArgumentException("Sku is required");
        }
        if(items.length == size) {
            int duplicateSize = this.size * 2;
            String[] tempItems = this.items;

            this.items = new String[duplicateSize];

            for (int i = 0; i < tempItems.length; i++) {
                this.items[i] = tempItems[i];
            }

        }

        items[size] = sku;
        size++;
    }

    // Part A
    public String get(int index) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index+ " out of bounds for size " + size);
        }

        return items[index];
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return items.length;
    }

    // Part B
    public boolean contains(String sku) {
        if(sku == null) {
            return false;
        }

        for (String item : items) {
            boolean isEqual = sku.equals(item);
            if (isEqual) return true;
        }

        return false;
    }

    // Part B
    public String removeAt(int index) {
        String item = "";
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }

        String removed = items[index];
        int lastItemPos = size - 1;

        // puxar cada item da direita uma casa para a esquerda
        for (int i = index; i < lastItemPos; i++) {
            items[i] = items[i + 1];
        }

        items[lastItemPos] = null;

        size--;

        return removed;
    }
}
