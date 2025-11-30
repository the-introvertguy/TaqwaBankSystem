import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;

public class AuthService {

    private static final String FILE_NAME = "users.txt";

    public AuthService() {}

     private String hashPassword(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) {
                 sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            // Don't return plaintext on failure - fail fast so callers don't store unhashed passwords.
            throw new RuntimeException("Failed to hash password", e);
        }
    }
    public boolean register(User user) {
        if (isUserExists(user.getUsername())) {
            return false;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(
                user.getUsername() + "|" +
                user.getFullname() + "|" +
                user.getPassword() + "|" +
                user.getEmail() + "|" + 
                user.getPhone() + "|" + 
                0
            );
            writer.newLine();
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public static boolean saveUserData(User user) {
        // Read the current file first (avoid truncating it before read), then overwrite.
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(user.getUsername())) {
                    sb.append(
                        user.getUsername() + "|" +
                        user.getFullname() + "|" +
                        user.getPassword() + "|" +
                        user.getEmail() + "|" +
                        user.getPhone() + "|" +
                        user.getBalance()
                    ).append("\n");
                } else {
                    sb.append(line).append("\n");
                }
            }
            reader.close();

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                writer.write(sb.toString());
            }
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public static User loadUser(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(username)) {
                    return new User(
                        parts[0],
                        parts[2], // hashed password
                        parts[1],
                        parts[3],
                        parts[4],
                        Double.parseDouble(parts[5])
                    );
                }
            }
            return null;
        } catch (IOException e) {
            return null;
        }
    }

    public static ArrayList<User> loadAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                User user = new User(
                    parts[0],
                    parts[2], // hashed password
                    parts[1],
                    parts[3],
                    parts[4],
                    Double.parseDouble(parts[5])
                );
                users.add(user);
            }
            return users;
        } catch (IOException e) {
            return users;
        }
    }

    static boolean isUserExists(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(username)) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            return false;
        }
    }
    

    public boolean login(String username, String password) {
        String hashed = hashPassword(password);

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(username)) {
                    String stored = parts[2];
                    boolean matches = MessageDigest.isEqual(
                        hashed.getBytes(StandardCharsets.UTF_8),
                        stored.getBytes(StandardCharsets.UTF_8)
                    );
                    if (matches) {
                        // Store hashed password in the in-memory user object to avoid accidentally
                        // overwriting the stored hashed password with plaintext later.
                        User curUser = new User(username, hashed, parts[1], parts[3], parts[4], Double.parseDouble(parts[5]));
                        DashboardController.currentUser = curUser;
                        return true;
                    }
                }
            }

            return false;

        } catch (IOException e) {
            return false;
        }
    }


    public User createUser(String username, String password, String fullName,
                           String email, String phone) {

        return new User(
            username,
            hashPassword(password), // hashed
            fullName,
            email,
            phone , 0               // balance always 0
        );
    }
}
