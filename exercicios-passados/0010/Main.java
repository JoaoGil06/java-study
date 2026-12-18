import shop.giftcards.GiftCard;

void main() {
    GiftCard card = new GiftCard("GIFT-RITA", new BigDecimal("50"));
    IO.println(card.getCode() + ": " + card.getBalance() + " €");

    card.redeem(new BigDecimal("19.99"));
    IO.println("After redeem 19.99: " + card.getBalance() + " €");

    card.topUp(new BigDecimal("10"));
    IO.println("After top-up 10: " + card.getBalance() + " €");

    IO.println("Left to pay: " + card.pay(new BigDecimal("55.00")) + " €");
    IO.println("Balance: " + card.getBalance() + " €");
}