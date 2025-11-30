import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class loginPageController {
    @FXML
    private Label authLabel;
    @FXML
    private Button loginbtn;
    @FXML
    private TextField usernameField;
    @FXML
    private TextField passwordField;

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
    void handleLogin(ActionEvent event) throws Exception {
        String username = usernameField.getText();
        String password = passwordField.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            authLabel.setTextFill(Color.web("#ff0000ff"));
            authLabel.setText("Please enter username and password.");
            return;
        }
        
        AuthService auth = new AuthService();

        if(username.equals("admin") && password.equals("admin")) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("adminPage.fxml"));
                Scene scene = new Scene(root);
                Stage stage = App.getStage();
                stage.setScene(scene);
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        
        if (auth.login(username, password)) {
            authLabel.setTextFill(Color.web("#00fa00b1"));
            authLabel.setText("Login successful!");
            
            try {
                Parent root = FXMLLoader.load(getClass().getResource("dashboard.fxml"));
                Scene scene = new Scene(root);
                Stage stage = App.getStage();
                stage.setScene(scene);
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            authLabel.setTextFill(Color.web("#ff0000ff"));
            authLabel.setText("Invalid username or password.");
        }
}

    


}
