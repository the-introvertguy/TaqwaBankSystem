import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class editAccountController {
    @FXML
    private TextField usernameField;
    @FXML
    private TextField fullnameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField phoneField;
    @FXML
    private Button loadBtn;
    @FXML
    private Button saveBtn;
    @FXML
    private Text statusLabel;
    
    private User currentLoadedUser;

    @FXML
    void loadUserData() {
        String username = usernameField.getText().trim();
        
        if(username.isEmpty()) {
            showStatus("Please enter a username!", Color.RED);
            return;
        }
        
        User user = AuthService.loadUser(username);
        
        if(user == null) {
            showStatus("User not found!", Color.RED);
            clearFields();
            return;
        }
        
        currentLoadedUser = user;
        fullnameField.setText(user.getFullname());
        emailField.setText(user.getEmail());
        phoneField.setText(user.getPhone());
        showStatus("User loaded successfully!", Color.GREEN);
    }

    @FXML
    void saveUserData() {
        if(currentLoadedUser == null) {
            showStatus("Please load a user first!", Color.RED);
            return;
        }
        
        String fullname = fullnameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        
        if(fullname.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            showStatus("All fields must be filled!", Color.RED);
            return;
        }
        
        // Update the user object with new values
        currentLoadedUser = new User(
            currentLoadedUser.getUsername(),
            currentLoadedUser.getPassword(),
            fullname,
            email,
            phone,
            currentLoadedUser.getBalance()
        );
        
        // Save to file
        if(AuthService.saveUserData(currentLoadedUser)) {
            showStatus("User information saved successfully!", Color.GREEN);
        } else {
            showStatus("Failed to save user information!", Color.RED);
        }
    }

    @FXML
    void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("adminPage.fxml"));
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showStatus(String message, Color color) {
        if(statusLabel != null) {
            statusLabel.setText(message);
            statusLabel.setFill(color);
        }
    }

    private void clearFields() {
        fullnameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        currentLoadedUser = null;
    }
}
