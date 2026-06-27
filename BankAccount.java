import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {

    private final String accountNumber;
    private final String accountHolder;
    private double balance;

    private final List<Transaction> transactionHistory = new ArrayList<>();

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }

    public String getAccountHolder() { return accountHolder; }

    public synchronized void deposit(double amount, String performedBy) {
        balance += amount;

        Transaction t = new Transaction("DEPOSIT", amount, balance, performedBy);
        transactionHistory.add(t);

        System.out.println(performedBy + " deposited " + amount);
    }

    public synchronized void withdraw(double amount, String performedBy)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        balance -= amount;

        Transaction t = new Transaction("WITHDRAW", amount, balance, performedBy);
        transactionHistory.add(t);

        System.out.println(performedBy + " withdrew " + amount);
    }

    public synchronized double getBalance() {
        return balance;
    }

    public synchronized List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    @Override
    public String toString() {
        return "Account Holder: " + accountHolder +
                " Balance: " + balance;
    }
}   