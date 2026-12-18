package shop.giftcards;

import java.math.BigDecimal;



public class GiftCard {
    public enum Status {
        ACTIVE, BLOCKED
    }

    private final String code;
    private BigDecimal balance;
    private Status status;

    public GiftCard(String code, BigDecimal balance) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Code is required");
        }
        if (balance == null || balance.signum() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative: " + balance);
        }
        this.code = code;
        this.balance = balance.setScale(2);
        this.status = Status.ACTIVE;
    }

    public String getCode() {
        return code;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    void ensureNotBlocked() {
        if(status() == Status.BLOCKED) {
            throw new IllegalStateException("Gift card is blocked: " + code);
        }
    }

    void redeem(BigDecimal amount) {
        ensureNotBlocked();

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance: " + balance);
        }

        balance = balance.subtract(amount);
    }

    public void topUp(BigDecimal amount) {
        ensureNotBlocked();

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }



        balance = balance.add(amount);
    }

    public Status status() {
        return this.status;
    }

    public void block() {
        this.status = Status.BLOCKED;
    }
}
