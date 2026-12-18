void main() {
    String customer = "Rita";
    int quantity = 3;
    BigDecimal unitPrice = new BigDecimal("49.90");
    BigDecimal vatRate = new BigDecimal("0.23");

    BigDecimal subTotal = BigDecimal.valueOf(quantity).multiply(unitPrice);
    BigDecimal vat = subTotal.multiply(vatRate).setScale(2, RoundingMode.HALF_UP);

    BigDecimal total = subTotal.add(vat);

    IO.println("Customer: " + customer);
    IO.println("Subtotal: " + subTotal + "€");
    IO.println("VAT(" + vatRate +"): " + vat + "€");
    IO.println("Total: " + total + "€");
}