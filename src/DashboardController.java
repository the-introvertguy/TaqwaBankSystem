import java.io.IOException;

import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DashboardController {
    static User currentUser;
    @FXML
    private Label nameLabel;
    @FXML
    private Label balanceLabel;
    @FXML
    private Button relButton;
    @FXML
    private Button depositBtn;
    @FXML
    private Button withdawBtn;
    @FXML
    private Button transfButton;
    @FXML
    private Label invalidLabel;

    @FXML
    void depositAc() {
        currentUser.deposit(100);
        AuthService.saveUserData(currentUser);
        reload();
    }

    @FXML
    private TextField amountField;
    @FXML
    private TextField referceField;
    @FXML
    private Button goBtn;
    static int curAction = -1;

    @FXML
    void depoBtn() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("depoAndwithdraw.fxml"));
            Parent root = loader.load();
            DepoAndWithdrawController controller = loader.getController();
            controller.setAction(1); // 1 for deposit
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void withdrawBtn() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("depoAndwithdraw.fxml"));
            Parent root = loader.load();
            DepoAndWithdrawController controller = loader.getController();
            controller.setAction(2); // 2 for withdraw
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    void transferBtn() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("transferPage.fxml"));
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();}
        }

    
    @FXML
    void statementsBtn() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("statementPage.fxml"));
        Stage stage = App.getStage();
        stage.setScene(new Scene(root));
        stage.show();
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

    @FXML
    public void initialize() {
        updateLabels();
    }

    private void updateLabels() {
        if (currentUser != null) {
            nameLabel.setText("Hi, " + currentUser.getFullname() + "!");
            balanceLabel.setText(""+currentUser.getBalance()+" ৳ ");
        }
    }

    @FXML
    void reload() {
        updateLabels();
    }
    

}
