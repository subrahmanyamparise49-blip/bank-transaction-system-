public class TransactionThread implements Runnable {

    public enum Type { DEPOSIT, WITHDRAW }

    private final BankAccount account;
    private final Type type;
    private final double amount;
    private final String customerName;

    public TransactionThread(BankAccount account, Type type,
                             double amount, String customerName) {
        this.account = account;
        this.type = type;
        this.amount = amount;
        this.customerName = customerName;
    }

    @Override
    public void run() {
        try {
            switch (type) {
                case DEPOSIT -> account.deposit(amount, customerName);
                case WITHDRAW -> account.withdraw(amount, customerName);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}