import java.util.HashMap;
import java.util.Map;

public class Bank {

    private final Map<String, BankAccount> accounts = new HashMap<>();

    public synchronized void addAccount(BankAccount account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public synchronized BankAccount getAccount(String accNo) {
        return accounts.get(accNo);
    }
}