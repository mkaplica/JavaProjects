package org.example.lab4.UI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.lab4.models.Database;

import java.util.Objects;

public class FitnessTracker extends Application {
    @Override
    public void start(Stage stage){
        try {
            Database.createDatabase();

            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/org/example/lab4/fitnesstracker-login.fxml")));
            Scene scene = new Scene(root);
            stage.setTitle("Fitness Tracker");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}