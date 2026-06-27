import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private final String type;
    private final double amount;
    private final double balanceAfter;
    private final String performedBy;
    private final LocalDateTime timestamp;

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Transaction(String type, double amount, double balanceAfter, String performedBy) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.performedBy = performedBy;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("[%s] %-12s | By: %-12s | Amount: %10.2f | Balance: %10.2f",
                timestamp.format(FMT), type, performedBy, amount, balanceAfter);
    }
}