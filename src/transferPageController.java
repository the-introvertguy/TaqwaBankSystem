import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class transferPageController {
    @FXML
    private Label invalidLabel;
    
    @FXML
    private Button actionBtn;
    
    @FXML
    private TextField referencTextField;

    @FXML
    private TextField amounTextField;

    @FXML
    public void initialize() {
        
    }

    @FXML
    void transfer() {
        String refUsername = referencTextField.getText();
        invalidLabel.setTextFill(Color.web("#ff2f2fff"));
        if(!AuthService.isUserExists(refUsername)) {
            invalidLabel.setText("Invalid username. ");
            return;
        } else {
            invalidLabel.setText("");
        }
        if(amounTextField.getText().isEmpty()) {
            invalidLabel.setText(invalidLabel.getText() + " Enter an amount");
            return;
        }
        try {
            final int amount = Integer.parseInt(amounTextField.getText());
            if(DashboardController.currentUser.getBalance()< amount) {
                invalidLabel.setText("Not enough credit.");
            }
            User refUser = AuthService.loadUser(refUsername);
            if(!DashboardController.currentUser.transfer(refUser, amount)) {
                invalidLabel.setText("Transaction failed.");
                return;
            }
        } catch (NumberFormatException e ) {
            invalidLabel.setText("Please enter a valid number.");
        }
        goBack();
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
