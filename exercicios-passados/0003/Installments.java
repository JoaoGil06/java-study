void main() {
    int numberOfInstallments = 3;
    BigDecimal each = new BigDecimal("100.00").divide(new BigDecimal(numberOfInstallments), 2, RoundingMode.DOWN);
    BigDecimal rest = new BigDecimal("100.00").subtract(new BigDecimal(numberOfInstallments).multiply(each));

    BigDecimal total = each.add(rest).add(each).add(each);

    IO.println("Installment 1: " + each.add(rest) + " €");
    IO.println("Installment 2: " + each + " €");
    IO.println("Installment 3: " + each + " €");
    IO.println("Total: " + total + " €");
}