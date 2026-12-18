void main() {
    String cliente = "Ana";
    int quantidade = 2;
    // int quantidade = "tres";
    double precoUnitario = 49.90;
    double total = quantidade * precoUnitario;

    boolean envioGratis = total > 100;

    IO.println("Client: " + cliente);
    IO.println("Total: " + total);
    IO.println("Envio Grátis: " + envioGratis);

}