package org.example.lab4.UI;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.lab4.controller.Controller;
import org.example.lab4.models.WritingFromDatabase;
import org.example.lab4.programData.AppData;
import org.example.lab4.programData.Workout;

public class FitnessTrackerWorkoutController {

    private Stage stage;
    private Scene scene;
    private Parent root;
    private int user_id;

    @FXML
    private TextField add_workout_name_text_field;

    @FXML
    private Label error_adding_workout;

    @FXML
    private Label error_removing_workout;

    @FXML
    private Label error_adding_exercise;

    @FXML
    private TableView<Workout> workout_table;

    @FXML
    private TableColumn<Workout, String> workout_name_column;

    Controller controller = new Controller();

    public void addWorkout(ActionEvent event) {
        error_adding_workout.setText("");
        String name = add_workout_name_text_field.getText();
        if (name == null || name.trim().isEmpty()) {
            error_adding_workout.setText("Error adding workout.");
            return;
        }
        controller.addingWorkoutsController(name, user_id);
        add_workout_name_text_field.clear();
        initialize();
    }

    public void switchToExerciseScene(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/lab4/fitnesstracker-exercise.fxml"));
            root = loader.load();
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void switchToMenuScene(ActionEvent event){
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

    @FXML
    public void initialize() {
        workout_name_column.setCellValueFactory(new PropertyValueFactory<>("name"));
        loadWorkouts();
    }

    private void loadWorkouts() {
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        user_id = AppData.getInstance().getUserId();
        ObservableList<Workout> workouts = FXCollections.observableArrayList(writingFromDatabase.getWorkoutsForUser(user_id));
        workout_table.setItems(workouts);
    }

    public void removeWorkout(){
        error_removing_workout.setText("");
        ObservableList<Workout> workouts, workout;
        workouts = workout_table.getItems();
        workout = workout_table.getSelectionModel().getSelectedItems();
        if(workout.isEmpty())
            error_removing_workout.setText("No workout was selected");
        workout.forEach(w -> {
            String name = w.getName();
            System.out.println(name);
            workouts.remove(w);
            controller.removingWorkoutsController(name, user_id);});
    }

    public void selectWorkout(ActionEvent event) {
        error_adding_exercise.setText("");
        Workout selectedWorkout = workout_table.getSelectionModel().getSelectedItem();
        if (selectedWorkout != null) {
            Workout workout = new Workout(selectedWorkout.getName());
            WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
            AppData.getInstance().setWorkoutId(writingFromDatabase.getIdFromWorkout(workout, user_id));
            System.out.println("Workout ID set in AppData: " + AppData.getInstance().getWorkoutId());
            switchToExerciseScene(event);
        } else {
            error_adding_exercise.setText("No workout was selected.");
        }
    }
}