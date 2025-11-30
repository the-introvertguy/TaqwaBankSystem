import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.util.ArrayList;

public class ViewAllUserController {
    private static int index = 0;
    private ArrayList<User> users = new ArrayList<>();
    
    @FXML
    private Button prevBtn;
    @FXML
    private Button nextBtn;

    public void initialize() {
        index = 0;
        loadAllUsers();
        updateUI();
    }
    
    private void loadAllUsers() {
        users = AuthService.loadAllUsers();
    }

    @FXML
    private Label username1;
    @FXML
    private Label username2;
    @FXML
    private Label username3;
    @FXML
    private Label username4;
    @FXML
    private Label username5;
    
    @FXML
    private Label fullname1;
    @FXML
    private Label fullname2;
    @FXML
    private Label fullname3;
    @FXML
    private Label fullname4;
    @FXML
    private Label fullname5;

    @FXML
    private Label email1;
    @FXML
    private Label email2;
    @FXML
    private Label email3;
    @FXML
    private Label email4;
    @FXML
    private Label email5;

    @FXML
    private Label balance1;
    @FXML
    private Label balance2;
    @FXML
    private Label balance3;
    @FXML
    private Label balance4;
    @FXML
    private Label balance5;

    @FXML
    void setNext() {
        if(index + 5 < users.size()) {
            index += 5;
            updateUI();
        }
    }

    @FXML
    void setPrevious() {
        if(index - 5 >= 0) {
            index -= 5;
            updateUI();
        }
    }

    @FXML
    private void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("adminPage.fxml"));
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateUI() {
        Label[] usernameLabels = {username1, username2, username3, username4, username5};
        Label[] fullnameLabels = {fullname1, fullname2, fullname3, fullname4, fullname5};
        Label[] emailLabels = {email1, email2, email3, email4, email5};
        Label[] balanceLabels = {balance1, balance2, balance3, balance4, balance5};
        
        // Clear all labels first
        for(int i = 0; i < 5; i++) {
            usernameLabels[i].setText("");
            fullnameLabels[i].setText("");
            emailLabels[i].setText("");
            balanceLabels[i].setText("");
        }
        
        // Fill labels with user data starting from current index
        for(int i = 0; i < 5 && index + i < users.size(); i++) {
            User user = users.get(index + i);
            usernameLabels[i].setText(user.getUsername());
            fullnameLabels[i].setText(user.getFullname());
            emailLabels[i].setText(user.getEmail());
            balanceLabels[i].setText(String.valueOf(user.getBalance()));
        }
        
        // Disable previous button if at the beginning
        prevBtn.setDisable(index == 0);
        
        // Disable next button if no more users to show
        nextBtn.setDisable(index + 5 >= users.size());
    }
}
