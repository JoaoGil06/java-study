void main() {
    BigDecimal amount = new BigDecimal("200.00");
    int count = 3;
    BigDecimal cent = new BigDecimal("0.01");

    BigDecimal base = amount.divide(BigDecimal.valueOf(count), 2, RoundingMode.DOWN);
    BigDecimal remainder = amount.subtract(base.multiply(BigDecimal.valueOf(count)));
    BigDecimal sum = BigDecimal.ZERO;

    for (int i = 1; i <= count; i++) {
        BigDecimal installment = base;
        if (remainder.compareTo(BigDecimal.ZERO) > 0) {
            installment = installment.add(cent);
            remainder = remainder.subtract(cent);
        }
        sum = sum.add(installment);
        IO.println("Installment " + i + ": " + installment + " €");
    }
    IO.println("Sum: " + sum + " €");
}