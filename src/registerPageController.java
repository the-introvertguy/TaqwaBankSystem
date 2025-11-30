
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.control.Label;

public class registerPageController {
    @FXML
    private Button registerbtn;
    @FXML
    private Button backBtn;
    @FXML
    private Label usernameTakenLabel;
    @FXML
    private Label passwordLabel;
    @FXML
    private Label promptLabel;
    @FXML
    private TextField fullnameField;;
    @FXML
    private TextField usernameField;
    @FXML
    private TextField passwordField;
    @FXML
    private TextField confirmPasswordField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField phoneField;

    @FXML
    void goBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("kichuekta.fxml"));
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleRegister(ActionEvent event) {
        String fullname = fullnameField.getText();
        String username = usernameField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();

        if (fullname.isEmpty() || username.isEmpty() || password.isEmpty() ||
                confirmPassword.isEmpty() || email.isEmpty() || phone.isEmpty()) {

            promptLabel.setTextFill(Color.web("#001d3cff"));
            promptLabel.setText("Please fill in all fields.");
            return;
        }

        boolean flag1 = password.equals(confirmPassword),
            flag2 = !isUsernameTaken(username);

        usernameTakenLabel.setText("");
        passwordLabel.setText("");
        if(!flag1 && !flag2) {
            passwordLabel.setTextFill(Color.web("#ff0000ff"));
            passwordLabel.setText("Passwords do not match!");

            usernameTakenLabel.setTextFill(Color.web("#ff0000ff"));
            usernameTakenLabel.setText("username taken");
            return;
        } else if(!flag1 || !flag2) {
            if(!flag1) {
                passwordLabel.setTextFill(Color.web("#ff0000ff"));
                passwordLabel.setText("Passwords do not match!");
            } else {
                usernameTakenLabel.setTextFill(Color.web("#ff0000ff"));
                usernameTakenLabel.setText("username taken");
            }
            return;
        }
        
        AuthService auth = new AuthService();
        User user = auth.createUser(username, password, fullname, email, phone);
        auth.register(user);
        DashboardController.currentUser = user;
        toDashboard();
        
    }

    void toDashboard() {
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

    private static boolean isUsernameTaken(String username) {
        return AuthService.isUserExists(username);
    }

}
