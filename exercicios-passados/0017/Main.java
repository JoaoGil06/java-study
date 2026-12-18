void main() {
    String[] marketplaceOrder = {
        "MUG;2;7.50",
        "TSHIRT;1;19.90",
        "SOCKS;3;4,50",
        "CAP;1;12.00",
        "mug;1;7.50"
    };
    Cart cart = OrderImport.toCart(marketplaceOrder);
    Checkout.printReceipt(cart, "BLACK20", new PercentOff(20));
}
