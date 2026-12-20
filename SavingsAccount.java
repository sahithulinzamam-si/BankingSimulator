import java.math.BigDecimal;

public class SavingsAccount extends Account {
    private static final BigDecimal MIN_BALANCE = new BigDecimal("500.00");

    public SavingsAccount(String accountNumber, String holderName, BigDecimal initialDeposit) {
        super(accountNumber, holderName, initialDeposit);
    }

    @Override
    public void withdraw(BigDecimal amount) throws InsufficientBalanceException {
        validatePositive(amount);
        BigDecimal after = balance.subtract(amount);
        if (after.compareTo(MIN_BALANCE) < 0) {
            throw new InsufficientBalanceException(
                "Minimum balance of " + MIN_BALANCE + " required."
            );
        }
        balance = after;
        history.add("WITHDRAW -" + amount + " | Bal: " + balance);
    }
}