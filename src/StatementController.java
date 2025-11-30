import java.util.ArrayList;
import java.util.Collections;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class StatementController {
    private static int index = 0;
    private ArrayList<Transaction> transactions = new ArrayList<>();
    
    public void initialize() {
        index = 0;
        setArray(DashboardController.currentUser.getUsername());
        Collections.reverse(transactions);
        updateUI();
    }
    
    private void setArray(String username) {
        transactions = saveService.loadTransactions(username);
    }
    
    @FXML 
    private Label type1;
    @FXML 
    private Label type2;
    @FXML 
    private Label type3;
    @FXML 
    private Label type4;
    @FXML 
    private Label type5;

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
    private Label reference1;
    @FXML 
    private Label reference2;
    @FXML 
    private Label reference3;
    @FXML 
    private Label reference4;
    @FXML 
    private Label reference5;

    @FXML 
    private Label amount1;
    @FXML 
    private Label amount2;
    @FXML 
    private Label amount3;
    @FXML 
    private Label amount4;
    @FXML 
    private Label amount5;

    @FXML
    private Button prevBtn;
    @FXML
    private Button nextBtn;

    @FXML
    void setNext() {
        if(index + 5 < transactions.size()) {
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

    private void updateUI() {
        Label[] typeLabels = {type1, type2, type3, type4, type5};
        Label[] usernameLabels = {username1, username2, username3, username4, username5};
        Label[] referenceLabels = {reference1, reference2, reference3, reference4, reference5};
        Label[] amountLabels = {amount1, amount2, amount3, amount4, amount5};
        
        for(int i = 0; i < 5; i++) {
            typeLabels[i].setText("");
            usernameLabels[i].setText("");
            referenceLabels[i].setText("");
            amountLabels[i].setText("");
        }
        
        for(int i = 0; i < 5 && index + i < transactions.size(); i++) {
            Transaction transaction = transactions.get(index + i);
            typeLabels[i].setText(transaction.getType());
            usernameLabels[i].setText(transaction.getUsername());
            referenceLabels[i].setText(transaction.getReference());
            amountLabels[i].setText(String.valueOf(transaction.getAmount()));
        }
        
        prevBtn.setDisable(index == 0);
        
        nextBtn.setDisable(index + 5 >= transactions.size());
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

