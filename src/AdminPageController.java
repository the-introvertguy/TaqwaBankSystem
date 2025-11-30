import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class AdminPageController {
    @FXML
    void viewAllTransactions() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("allStatements.fxml"));
            Scene scene = new Scene(root);
            App.getStage().setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void viewAllUsers() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("viewAllUser.fxml"));
            Scene scene = new Scene(root);
            App.getStage().setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void editUser() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("editAccount.fxml"));
            Scene scene = new Scene(root);
            App.getStage().setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("loginPage.fxml"));
            Scene scene = new Scene(root);
            App.getStage().setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}