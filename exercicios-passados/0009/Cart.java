void main() {
    String[] prices = { "19.99", "5.50", "49.90" };
    String[] quantities = { "2", " 3 ", "1" };

    OrderLine[] lines = toLines(prices, quantities);


    for(OrderLine line : lines) {
        IO.println(line + " -> " + line.total() + " €");
    }

    BigDecimal sub = subtotal(lines);
    IO.println("Subtotal: " + sub + " €");


}

record OrderLine(BigDecimal price, int quantity) {

    OrderLine{
        if(quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive: " + quantity);
        }

        if(price.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }

    }

    BigDecimal total() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}

OrderLine[] toLines(String[] prices, String[] quantities) {
    OrderLine[] result = new OrderLine[prices.length];

    for(int i = 0; i < prices.length; i++) {
        BigDecimal price = new BigDecimal(prices[i].trim());
        int quantity = Integer.parseInt(quantities[i].trim());

        OrderLine item = new OrderLine(price, quantity);

        result[i] = item;
    }
    return result;
}

BigDecimal subtotal(OrderLine[] lines) {
    BigDecimal subTotal = BigDecimal.ZERO.setScale(2);

    for(OrderLine line : lines) {
        subTotal = subTotal.add(line.total());
    }

    return subTotal;
}