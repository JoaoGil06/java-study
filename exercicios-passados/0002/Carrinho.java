void main() {
    BigDecimal cartItem01 = new BigDecimal("10.00");
    BigDecimal cartItem02 = new BigDecimal("58.02");
    BigDecimal cartItem03 = new BigDecimal("31.99");

    BigDecimal total = cartItem01.add(cartItem02).add(cartItem03);

    IO.println("Total: " + total);

    BigDecimal freeShippingThreshold = new BigDecimal("100");
    boolean hasFreeShipping = total.compareTo(freeShippingThreshold) > 0;

    IO.println("Envio Grátis: " + hasFreeShipping);
}