package org.example.lab4.UI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.lab4.models.InsertingToDatabase;
import org.example.lab4.models.WritingFromDatabase;
import org.example.lab4.programData.AppData;
import org.example.lab4.programData.User;

public class FitnessTrackerLoginController {

    private int user_id;

    @FXML
    private TextField username_text_field;

    @FXML
    private TextField email_text_field;

    @FXML
    private Label error_login_label;

    private Stage stage;
    private Scene scene;
    private Parent root;

    public void login(ActionEvent event) {
        String username = username_text_field.getText();
        String email = email_text_field.getText();

        if (username == null || username.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            System.out.println("Username or email cannot be empty.");
            error_login_label.setText("Username or email cannot be empty.");
            return;
        }

        User user = new User(username, email);
        InsertingToDatabase insertingToDatabase = new InsertingToDatabase();
        insertingToDatabase.addUser(user);

        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        AppData.getInstance().setUserId(writingFromDatabase.getIdFromUser(user));
        System.out.println("User ID set in AppData: " + AppData.getInstance().getUserId());

        switchToMenuScene(event);
    }

    public void switchToMenuScene(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/lab4/fitnesstracker-menu.fxml"));
            root = loader.load();
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}