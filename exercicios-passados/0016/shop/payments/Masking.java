package shop.payments;

// Helper for the payments: shows only the last digits of a card number or a phone.
class Masking {

    private Masking() {}

    public static String lastDigits(String digits, int count) {
        return digits.substring(digits.length() - count);
    }
}
