import java.math.BigDecimal;

public class GiftCard {
    private final String code;
    private BigDecimal balance;

    public GiftCard(String code, BigDecimal balance) {
        if(code == null || code.isBlank()) throw new IllegalArgumentException("Code is required");

        if(balance.signum() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative: " + balance);
        }

        this.code = code;
        this.balance = balance.setScale(2);
    }

    public String getCode() {
        return this.code;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void redeem(BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }

        if(balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance: " + balance);
        }

        balance = balance.subtract(amount);
    }

    // Carregar o saldo
    public void topUp(BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }

        balance = balance.add(amount);
    }

    public BigDecimal pay(BigDecimal orderTotal) {
        if (orderTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + orderTotal);
        }

        BigDecimal amountToRedeem = balance.min(orderTotal);

        if (amountToRedeem.compareTo(BigDecimal.ZERO) > 0) {
            this.redeem(amountToRedeem);
        }

        // Isto funciona sempre porque se o balance for maior, já só devolve o orderTotal e orderTotal - orderTotal = 0;
        return orderTotal.subtract(amountToRedeem);
    }
}