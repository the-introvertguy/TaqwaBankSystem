public class User {
    private String username;
    private String fullname;
    private String email;
    private String phone;
    private double balance;
    private String password;

    public User(String username,String password, String fullname, String email, String phone, double balance) {
        this.username = username;
        this.fullname = fullname;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public String getFullname() {
        return fullname;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public double getBalance() {
        return balance;
    }
    public String getPassword() {
        return password;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            Transaction transaction = new Transaction(username, "", 0, amount);
            saveService.saveTransacction(transaction);
            AuthService.saveUserData(DashboardController.currentUser);
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            Transaction transaction = new Transaction(username, "", 1, amount);
            saveService.saveTransacction(transaction);
            AuthService.saveUserData(DashboardController.currentUser);

            return true;
        }
        return false;
    }

    public boolean transfer(User recipient, double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            recipient.balance += amount;
            // Save only one transaction from sender's perspective with recipient in reference
            Transaction senderTransaction = new Transaction(username, recipient.getUsername(), 2, amount);
            saveService.saveTransacction(senderTransaction);
            AuthService.saveUserData(recipient);
            AuthService.saveUserData(DashboardController.currentUser);

            return true;
        }
        return false;
    }
}
