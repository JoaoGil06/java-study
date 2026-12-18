import shop.giftcards.GiftCardPayment;

void main() {
    GiftCardPayment gift = new GiftCardPayment();
    ReceiptPrinter printer = new ReceiptPrinter();
    IO.println(gift.fee());
    IO.println(printer.line(gift));
}
