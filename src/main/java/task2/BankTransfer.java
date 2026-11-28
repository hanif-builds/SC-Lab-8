package task2;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * An immutable bank transfer that can never exist in an invalid state.
 * A record's fields are final, and BigDecimal is immutable, so nothing can change after creation.
 * Bad input is rejected in the constructor (fail fast), at the exact place the mistake was made.
 */
public record BankTransfer(String fromAccount, String toAccount, BigDecimal amount) {

    // Compact constructor: runs before the fields are assigned.
    public BankTransfer {
        Objects.requireNonNull(fromAccount, "fromAccount must not be null");
        Objects.requireNonNull(toAccount, "toAccount must not be null");
        Objects.requireNonNull(amount, "amount must not be null");

        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be strictly positive, got " + amount);
        }
    }
}
