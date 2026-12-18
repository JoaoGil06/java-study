void main() {
    printOrder(new BigDecimal("20.00"));
    printOrder(new BigDecimal("50.00"));
    printOrder(new BigDecimal("100.00"));
    printOrder(new BigDecimal("100.01"));
}

BigDecimal shippingFor(BigDecimal total) {
    if (total.compareTo(new BigDecimal("100")) > 0) {
        return new BigDecimal("0.00");
    } else if (total.compareTo(new BigDecimal("50")) > 0) {
        return new BigDecimal("2.99");
    }
    return new BigDecimal("4.99");
}

void printOrder(BigDecimal total) {
    BigDecimal shipping = shippingFor(total);
    IO.println("Order total: " + total + " €");
    IO.println("Shipping: " + shipping + " €");
    IO.println("To pay: " + total.add(shipping) + " €");
    IO.println();
}