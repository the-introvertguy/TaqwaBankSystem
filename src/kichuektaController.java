import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class kichuektaController {
    @FXML
    private Button loginbtn;

    @FXML
    private Button regbtn;

    @FXML
    void toLoginPage(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("loginPage.fxml"));
            Scene scene = new Scene(root);
            App.getStage().setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void toRegisterPage(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("registerPage.fxml"));
            Scene scene = new Scene(root);
            Stage stage = App.getStage();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
