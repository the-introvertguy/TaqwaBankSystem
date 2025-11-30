import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("kichuekta.fxml"));
        stage.setScene(new Scene(root, 400, 400));
        stage.show();
        primaryStage = stage;
    }
    public static Stage getStage() {
        return primaryStage;
    }
    public static void main(String[] args) throws Exception {
        launch(args);
    }
}
