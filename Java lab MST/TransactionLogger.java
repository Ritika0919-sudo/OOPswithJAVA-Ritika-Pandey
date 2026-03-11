import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TransactionLogger {
    private static final String FILE_NAME = "transactions.txt";

    public static void logTransaction(int accountNumber, String type, double amount) throws IOException {
        String record = accountNumber + " | " + type + " | " + amount;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(record);
            writer.newLine();
        }
    }
}