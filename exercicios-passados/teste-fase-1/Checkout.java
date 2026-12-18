void main() {
    String[] ritaPrices = { "19.99", "5.50", "49.90" };
    String[] ritaQuantities = { "2", " 3 ", "1" };
    // coupon: " black25 "

    String[] joaoPrices = { "12.00", "3.25" };
    String[] joaoQuantities = { "4", "2" };
    // coupon: "XMAS10"

    printCheckout("Rita", ritaPrices, ritaQuantities, " black25 ");
    printCheckout("João", joaoPrices, joaoQuantities, "XMAS10");
}

void printCheckout(String Customer, String[] prices, String[] quantities, String coupon) {
    BigDecimal subTotal = subTotal(prices, quantities);
    boolean isCouponValid = isValid(coupon);

    BigDecimal valueToDiscount = new BigDecimal("0.00");
    IO.println("Order for " + Customer);
    IO.println("Subtotal: " + subTotal + " €");

    if(isCouponValid) {
       BigDecimal percentageValue = new BigDecimal("25.00");
       valueToDiscount = (subTotal.multiply(percentageValue)).divide(new BigDecimal("100.00")).setScale(2, RoundingMode.HALF_UP);
       subTotal = subTotal.subtract(valueToDiscount);
    }

    IO.println("Discount: " + valueToDiscount + " €");

    BigDecimal shippingPrice = shippingFor(subTotal);
    BigDecimal total = subTotal.add(shippingPrice);

    IO.println("Shipping: " + shippingPrice + " €");
    IO.println("To pay: " + total + " €");

    BigDecimal[] installments = allocate(total, 3);

    for(int i = 0; i < installments.length; i++) {
        IO.println("Installment "+ (i + 1) + ": " + installments[i] + " €");
    }


    IO.println();

}

BigDecimal subTotal(String[] prices, String[] quantities) {
    BigDecimal subTotal = BigDecimal.ZERO;

    for(int i = 0; i < prices.length; i++) {
        BigDecimal price = new BigDecimal(prices[i].trim());
        int quantity = Integer.parseInt(quantities[i].trim());

        BigDecimal orderLine = BigDecimal.valueOf(quantity).multiply(price);

        subTotal = subTotal.add(orderLine);

    }

    return subTotal;
}

boolean isValid(String coupon) {
    String sanitized = coupon.trim().toUpperCase();

    return sanitized.equals("BLACK25");
}

BigDecimal shippingFor(BigDecimal amount) {
    if(amount.compareTo(new BigDecimal("100")) > 0) {
        return new BigDecimal("0.00");
    } else if(amount.compareTo(new BigDecimal("50")) > 0) {
        return new BigDecimal("2.99");
    } else {
        return new BigDecimal("4.99");
    }
}

BigDecimal[] allocate(BigDecimal amount, int count) {
    BigDecimal[] installments = new BigDecimal[count];
    BigDecimal cent = new BigDecimal("0.01");

    BigDecimal countInDecimals = new BigDecimal(count);

    BigDecimal installment = amount.divide(countInDecimals, 2, RoundingMode.DOWN);
    BigDecimal rest = amount.subtract(installment.multiply(countInDecimals));

    for(int i = 0; i < count; i++) {
        BigDecimal eachInstallment = installment;

        if(rest.compareTo(new BigDecimal("0.00")) > 0) {
            eachInstallment = eachInstallment.add(cent);
            rest = rest.subtract(cent);
        }

        installments[i] = eachInstallment;
    }

    return installments;
}
