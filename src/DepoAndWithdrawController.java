import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class DepoAndWithdrawController {
    @FXML
    private TextField amountField;
    @FXML
    private TextField referceField;
    @FXML
    private Button goBtn;
    @FXML
    private Text invalidLabel;
    @FXML
    private Button actionBtn;
    
    private int curAction = -1;

    public void setAction(int action) {
        this.curAction = action;
        updateUI();
    }

    private void updateUI() {
        if(curAction == 1) {
            actionBtn.setText("Deposit");
            amountField.setPromptText("Enter amount to deposit");
        } else if(curAction == 2) {
            actionBtn.setText("Withdraw");
            amountField.setPromptText("Enter amount to withdraw");
        }
    }

    @FXML 
    void actn() {
        if(amountField.getText().isEmpty()) {
            invalidLabel.setText("Please enter an amount!");
            return;
        }
        
        try {
            final int amount = Integer.parseInt(amountField.getText());
            if(curAction == 1) {
                DashboardController.currentUser.deposit(amount);
                AuthService.saveUserData(DashboardController.currentUser);
            } else if(curAction == 2) {
                if(!DashboardController.currentUser.withdraw(amount)) {
                    invalidLabel.setText("Transaction failed!");
                    return;
                }
                AuthService.saveUserData(DashboardController.currentUser);
            }
            goBack();
        } catch (NumberFormatException e) {
            invalidLabel.setText("Please enter a valid number!");
        }
    }

    @FXML
    void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("dashboard.fxml"));
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
