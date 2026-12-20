import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    protected BigDecimal balance;
    protected final List<String> history = new ArrayList<>();

    protected Account(String accountNumber, String holderName, BigDecimal initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        history.add("OPENED with " + initialDeposit);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public BigDecimal getBalance() { return balance; }
    public List<String> getHistory() { return Collections.unmodifiableList(history); }

    public void deposit(BigDecimal amount) {
        validatePositive(amount);
        balance = balance.add(amount);
        history.add("DEPOSIT +" + amount + " | Bal: " + balance);
    }

    public abstract void withdraw(BigDecimal amount) throws InsufficientBalanceException;

    protected void validatePositive(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
    }
}