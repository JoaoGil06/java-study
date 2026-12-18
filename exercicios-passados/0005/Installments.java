void main() {
    int count = 3;
    printInstallments(new BigDecimal("100.01"), count);
    printInstallments(new BigDecimal("200.00"), count);
    printInstallments(new BigDecimal("0.05"), count);

}

void printInstallments(BigDecimal amount, int count) {
    IO.println(amount + " € in " + count + " installments:");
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
        IO.println("  Installment " + i + ": " + installment + " €");
    }
    IO.println("  Sum: " + sum + " €");

}