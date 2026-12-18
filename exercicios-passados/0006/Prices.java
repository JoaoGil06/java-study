void main() {
    BigDecimal[] prices = { new BigDecimal("19.99"), new BigDecimal("5.50"), new BigDecimal("49.90") };
    BigDecimal subtotal = BigDecimal.ZERO;

    for (int i = 0; i < prices.length; i++) {
        subtotal = subtotal.add(prices[i]);
    }
    IO.println("Subtotal: " + subtotal + " €");
}
