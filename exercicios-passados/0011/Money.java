import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Money (BigDecimal amount, String currency){
    public static final String EUR = "EUR";
    public static final Money ZERO_EUR = euros("0");


    public Money { // compact constructor
        if(currency == null || currency.length() != 3) {
            throw new IllegalArgumentException("Currency must have 3 letters: " + currency);
        }

        amount = amount.setScale(2, RoundingMode.HALF_EVEN);
    }

    public static Money euros(String amount) {  // static factory
        return new Money(new BigDecimal(amount), EUR);
    }

    public Money plus(Money other) {
        currencyValidation(other.currency);

        return new Money(amount.add(other.amount), currency);
    }

    public Money times(int quantity) {
        if(quantity < 0) {
            throw new IllegalArgumentException("Quantity must not be negative: " + quantity);
        }

        BigDecimal multiply = amount.multiply(new BigDecimal(quantity));

        return new Money(multiply, currency);
    }

    public boolean isAtLeast(Money other) {
        this.currencyValidation(other.currency);

        return amount.compareTo(other.amount) >= 0;
    }



    private void currencyValidation(String otherCurrency) {
        if(!Objects.equals(otherCurrency, currency)) {
            throw new IllegalArgumentException("Currency mismatch: " + currency + " vs " + otherCurrency);
        }
    }
}