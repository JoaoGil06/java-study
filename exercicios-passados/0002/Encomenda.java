void main() {
    String cliente = "Rita";
    int quantidade = 3;
    BigDecimal precoUnitario = new BigDecimal("49.90");
    BigDecimal total = BigDecimal.valueOf(quantidade).multiply(precoUnitario);

    boolean envioGratis = total.compareTo(new BigDecimal("100")) > 0;

    IO.println("Cliente: " + cliente);
    IO.println("Total: " + total);
    IO.println("Envio Grátis: " + envioGratis);

}