import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService("accounts.csv");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Create  2.Deposit  3.Withdraw  4.Transfer  5.History  6.Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Acc No: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Initial Deposit: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        bank.createAccount(acc, name, amt);
                        System.out.println("Created.");
                    }
                    case "2" -> {
                        System.out.print("Acc No: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        bank.deposit(acc, amt);
                        System.out.println("Deposited.");
                    }
                    case "3" -> {
                        System.out.print("Acc No: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        bank.withdraw(acc, amt);
                        System.out.println("Withdrawn.");
                    }
                    case "4" -> {
                        System.out.print("From Acc: ");
                        String from = sc.nextLine().trim();
                        System.out.print("To Acc: ");
                        String to = sc.nextLine().trim();
                        System.out.print("Amount: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        bank.transfer(from, to, amt);
                        System.out.println("Transferred.");
                    }
                    case "5" -> {
                        System.out.print("Acc No: ");
                        String acc = sc.nextLine().trim();
                        Account a = bank.getAccount(acc);
                        System.out.println(a.getHolderName() + " | Balance: " + a.getBalance());
                        a.getHistory().forEach(System.out::println);
                    }
                    case "6" -> {
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (InsufficientBalanceException | IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}