
public class Transaction {
    private String username, reference = "";
    private int type;
    private double amount;

    public Transaction(String username, String reference, int type, double amount) {
        this.username = username;
        this.reference = reference;
        this.type = type;
        this.amount = amount;
    }
    

    public String getUsername() {
        return username;
    }
    public String getReference() {
        return reference;
    }
    public double getAmount() {
        return amount;
    }
    public String getType() {
        if(type == 0) {
            return "Deposit";
        } else if(type == 1) {
            return "Withdraw";
        } else {
            return "Transfer";
        }
    }
}
