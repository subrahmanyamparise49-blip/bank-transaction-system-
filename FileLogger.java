import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileLogger {

    private static final String FILE_NAME = "transactions.log";

    public static synchronized void log(String accountNumber, Transaction t) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write("Acc:" + accountNumber + " | " + t.toString());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Failed to write transaction log: " + e.getMessage());
        }
    }
}