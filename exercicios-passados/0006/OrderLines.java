void main() {
    BigDecimal[] prices = { new BigDecimal("19.99"), new BigDecimal("5.50"), new BigDecimal("49.90") };
    int[] quantities = { 2, 3, 1 };

    BigDecimal subTotal = BigDecimal.ZERO;
    for(int i = 0; i < prices.length; i++) {
        BigDecimal totalLine = BigDecimal.ZERO;
        int quantity = quantities[i];
        BigDecimal price = prices[i];
        totalLine = BigDecimal.valueOf(quantity).multiply(price);


        IO.println("Line " + (i + 1) + ": " + quantity + " x " + price + " € = " + totalLine + " €");
        subTotal = subTotal.add(totalLine);
    }

    IO.println("Subtotal: " + subTotal + " €");
    BigDecimal shipping = shippingFor(subTotal);
    IO.println("Shipping: " + shipping + " €");

    BigDecimal total = BigDecimal.ZERO;

    total = total.add(subTotal).add(shipping);
    IO.println("To pay: " + total + " €");
}

BigDecimal shippingFor(BigDecimal total) {
    if (total.compareTo(new BigDecimal("100")) > 0) {
        return new BigDecimal("0.00");
    } else if (total.compareTo(new BigDecimal("50")) > 0) {
        return new BigDecimal("2.99");
    }
    return new BigDecimal("4.99");
}