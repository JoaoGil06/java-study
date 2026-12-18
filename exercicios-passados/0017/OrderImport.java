import java.math.BigDecimal;

// Turns the rows sent by the marketplace ("SKU;quantity;unit price")
// into a Cart.
public final class OrderImport {

    private OrderImport() {
    }

    public static Cart toCart(String[] rows) {
        Cart cart = new Cart();
        for (int i = 0; i < rows.length; i++) {
            String row = rows[i];
            String[] fields = row.split(";");
            String sku = fields[0].strip().toUpperCase();
            String correctPrice = fields[2].replace(",", ".");
            int quantity = Integer.parseInt(fields[1].strip());
            try {
                BigDecimal unitPrice = new BigDecimal(correctPrice.strip());
                cart.add(sku, quantity, unitPrice);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid price in row " + (i + 1) + ": " + fields[2].strip());
            }
        }
        return cart;
    }
}
