import java.io.*;
import java.math.BigDecimal;
import java.util.*;

public class BankService {
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private final File storageFile;

    public BankService(String filePath) {
        this.storageFile = new File(filePath);
        load();
    }

    public void createAccount(String accNo, String name, BigDecimal initialDeposit) {
        if (accounts.containsKey(accNo)) {
            throw new IllegalArgumentException("Account already exists.");
        }
        if (initialDeposit == null || initialDeposit.compareTo(new BigDecimal("500.00")) < 0) {
            throw new IllegalArgumentException("Initial deposit must be at least 500.00.");
        }
        accounts.put(accNo, new SavingsAccount(accNo, name, initialDeposit));
        save();
    }

    public Account getAccount(String accNo) {
        Account acc = accounts.get(accNo);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        return acc;
    }

    public void deposit(String accNo, BigDecimal amount) {
        getAccount(accNo).deposit(amount);
        save();
    }

    public void withdraw(String accNo, BigDecimal amount) throws InsufficientBalanceException {
        getAccount(accNo).withdraw(amount);
        save();
    }

    public void transfer(String fromAcc, String toAcc, BigDecimal amount)
            throws InsufficientBalanceException {
        if (fromAcc.equals(toAcc)) {
            throw new IllegalArgumentException("Source and target accounts must differ.");
        }
        Account sender = getAccount(fromAcc);
        Account receiver = getAccount(toAcc);
        sender.withdraw(amount);
        receiver.deposit(amount);
        save();
    }

    private void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(storageFile))) {
            for (Account acc : accounts.values()) {
                String encodedHistory = Base64.getEncoder()
                        .encodeToString(String.join("||", acc.getHistory()).getBytes());
                String safeName = acc.getHolderName().replace("|", " ");
                pw.println(acc.getAccountNumber() + "|" + safeName + "|" + acc.getBalance() + "|" + encodedHistory);
            }
        } catch (IOException ex) {
            System.out.println("Save warning: " + ex.getMessage());
        }
    }

    private void load() {
        if (!storageFile.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(storageFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split("\\|", 4);
                if (parts.length < 4) continue;
                String accNo = parts[0];
                String name = parts[1];
                BigDecimal balance = new BigDecimal(parts[2]);
                SavingsAccount acc = new SavingsAccount(accNo, name, balance);
                acc.history.clear();
                String decoded = new String(Base64.getDecoder().decode(parts[3]));
                if (!decoded.isBlank()) {
                    acc.history.addAll(Arrays.asList(decoded.split("\\|\\|")));
                }
                accounts.put(accNo, acc);
            }
        } catch (IOException | RuntimeException ex) {
            System.out.println("Load warning: " + ex.getMessage());
        }
    }
}