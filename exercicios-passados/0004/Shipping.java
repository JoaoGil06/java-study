void main() {
    BigDecimal total = new BigDecimal("100.01");
    BigDecimal shipping;

    if (total.compareTo(new BigDecimal("100")) > 0) {
        shipping = new BigDecimal("0.00");
    } else if (total.compareTo(new BigDecimal("50")) > 0) {
        shipping = new BigDecimal("2.99");
    } else {
        shipping = new BigDecimal("4.99");
    }

    BigDecimal toPay = total.add(shipping);

    IO.println("Order total: " + total + " €");
    IO.println("Shipping: " + shipping + " €");
    IO.println("To pay: " + toPay + " €");
}