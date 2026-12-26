static class CardDeclinedException extends Exception {
    CardDeclinedException(String message) {
        super(message);
    }
}

void charge(String customerId) throws CardDeclinedException {
    throw new CardDeclinedException("Card declined");
}

void checkout() throws CardDeclinedException {
    charge("C-102");
    IO.println("Order paid");
}

void main() throws CardDeclinedException {
    IO.println("Start");
    checkout();
    IO.println("End");
}
