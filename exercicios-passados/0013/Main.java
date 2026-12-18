void main() {
    BigDecimal subtotal = new BigDecimal("40.00");
    DiscountPolicy[] policies = {
            new PercentOff(10),
            new FixedOff(new BigDecimal("5")),
            new FixedOff(new BigDecimal("50.00")),
            new NoDiscount()
    };
    for (DiscountPolicy policy : policies) {
        IO.println(describe(policy) + " -> " + policy.finalPrice(subtotal));
    }
    IO.println("Discount on 0.25: " + new PercentOff(10).discountFor(new BigDecimal("0.25")));
    new PercentOff(0);
}

String describe(DiscountPolicy policy) {
    return switch(policy) {
        case PercentOff p -> p.percent() + "% off";
        case FixedOff f -> f.amount() + " off";
        case NoDiscount ignored -> "No discount";
    };
}