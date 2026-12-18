void main() {
    Money book = Money.euros("12.50");
    Money mug = Money.euros("7.5");
    Money subtotal = book.times(3).plus(mug);
    IO.println("Subtotal: " + subtotal.amount() + " " + subtotal.currency());
    IO.println("Shipping at 45.00: " + Pricing.shippingFor(subtotal).amount());
    IO.println("Shipping at 49.99: " + Pricing.shippingFor(Money.euros("49.99")).amount());
    IO.println("Shipping at 50: " + Pricing.shippingFor(Money.euros("50")).amount());
    IO.println("Shipping at 120.00: " + Pricing.shippingFor(Money.euros("120.00")).amount());
    IO.println("VAT 10.00: " + Pricing.withVat(Money.euros("10.00")).amount());
    IO.println("VAT 1.50: " + Pricing.withVat(Money.euros("1.50")).amount());
    IO.println("VAT 0.99: " + Pricing.withVat(Money.euros("0.99")).amount());
    IO.println(Money.ZERO_EUR);
    Money dollars = new Money(new BigDecimal("10"), "USD");
    IO.println(subtotal.plus(dollars));
}
