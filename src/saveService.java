import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileReader;

public class saveService {
    private static final String FILE_NAME = "statement.txt";

    public saveService() {
    }

    public static void saveTransacction(Transaction transaction) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            String record = String.format("%s|%s|%s|%.2f\n",
                    transaction.getUsername(),
                    transaction.getReference(),
                    transaction.getType(),
                    transaction.getAmount());
            writer.write(record);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static ArrayList<Transaction> loadTransactions(String username) {
        ArrayList<Transaction> transactions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                // Only show transactions where the user is the sender (parts[0])
                if (parts[0].equals(username)) {
                    Transaction transaction = new Transaction(
                        parts[0], parts[1], parts[2].equals("Deposit") ? 0 : parts[2].equals("Withdraw") ? 1 : 2, Double.parseDouble(parts[3])
                    );
                    transactions.add(transaction);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    public static ArrayList<Transaction> loadAllTransactions() {
        ArrayList<Transaction> transactions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                
                Transaction transaction = new Transaction(
                    parts[0], parts[1], parts[2].equals("Deposit") ? 0 : parts[2].equals("Withdraw") ? 1 : 2, Double.parseDouble(parts[3])
                );
                transactions.add(transaction);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }
    
}
