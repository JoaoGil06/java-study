void main() {
    int count = 3;
    BigDecimal total1 = new BigDecimal("100.01");
    BigDecimal total2 = new BigDecimal("200.00");
    BigDecimal total3 = new BigDecimal("0.05");

    BigDecimal[] installments1 = allocate(total1, count);
    BigDecimal[] installments2 = allocate(total2, count);
    BigDecimal[] installments3 = allocate(total3, count);

    printInstallments(total1, installments1);
    printInstallments(total2, installments2);
    printInstallments(total3, installments3);

}

BigDecimal[] allocate(BigDecimal amount, int count) {
    BigDecimal cent = new BigDecimal("0.01");

    BigDecimal base = amount.divide(BigDecimal.valueOf(count), 2, RoundingMode.DOWN);
    BigDecimal remainder = amount.subtract(base.multiply(BigDecimal.valueOf(count)));

    BigDecimal[] allocations = new BigDecimal[count];

    for (int i = 0; i < count; i++) {
        BigDecimal installment = base;
        if (remainder.compareTo(BigDecimal.ZERO) > 0) {
            installment = installment.add(cent);
            remainder = remainder.subtract(cent);
        }

        allocations[i] = installment;
    }

    return allocations;

}

void printInstallments(BigDecimal total, BigDecimal[] installments ) {
    BigDecimal sum = BigDecimal.ZERO;
    IO.println(total + " € in " + installments.length + " installments:");
    for(int i = 0; i < installments.length; i++) {
        BigDecimal installment = installments[i];
        IO.println("  Installment " + (i + 1) + ": " + installment + " €");
        sum = sum.add(installment);
    }
    IO.println("  Sum: " + sum + " €");
}