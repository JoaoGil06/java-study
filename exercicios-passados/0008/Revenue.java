void main() {
    int[] dailyCents = { 900_000_000, 800_000_000, 700_000_000 };

    int sumInInt = 0;
    long sumInLong = 0L;
    for(int i = 0; i < dailyCents.length; i++) {
        sumInInt += dailyCents[i];
        sumInLong += dailyCents[i];
    }

    IO.println("int total: " + sumInInt);
    IO.println("long total: " + sumInLong);
    IO.println("In euros: " + BigDecimal.valueOf(sumInLong, 2) + " €");
}