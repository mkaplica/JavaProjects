package org.example.lab4.UI;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.lab4.controller.Controller;
import org.example.lab4.models.WritingFromDatabase;
import org.example.lab4.programData.AppData;
import org.example.lab4.programData.Exercise;

public class FitnessTrackerExerciseController {
    private Stage stage;
    private Scene scene;
    private Parent root;
    private int workout_id;
    private int user_id;

    Controller controller = new Controller();

    @FXML
    private TextField exercise_name_text_field;

    @FXML
    private TextField exercise_type_text_field;

    @FXML
    private TextField sets_text_field;

    @FXML
    private TextField value_text_field;

    @FXML
    private TextField unit_text_field;

    @FXML
    private Label error_adding_exercise;

    @FXML
    private Label error_removing_exercise;

    @FXML
    private TableView<Exercise> exercise_table;

    @FXML
    private TableColumn<Exercise, String> name_column;

    @FXML
    private TableColumn<Exercise, String> type_column;

    @FXML
    private TableColumn<Exercise, Integer> sets_column;

    @FXML
    private TableColumn<Exercise, Float> value_column;

    @FXML
    private TableColumn<Exercise, String> unit_column;

    public void addExercise() {
        error_adding_exercise.setText("");
        user_id = AppData.getInstance().getUserId();
        String name = exercise_name_text_field.getText();
        String type = exercise_type_text_field.getText();
        String setsText = sets_text_field.getText();
        String valueText = value_text_field.getText();
        String unitText = unit_text_field.getText();
        if (name == null || name.trim().isEmpty() && type == null || type.trim().isEmpty() &&
                setsText == null || setsText.trim().isEmpty() && valueText == null || valueText.trim().isEmpty() &&
                unitText == null || unitText.trim().isEmpty()) {
            error_adding_exercise.setText("Error adding exercise");
            exercise_name_text_field.clear();
            exercise_type_text_field.clear();
            sets_text_field.clear();
            value_text_field.clear();
            unit_text_field.clear();
            return;
        }
        try {
            int sets = Integer.parseInt(setsText);
            float value = Float.parseFloat(valueText);
            String unit = unitText.trim();
            controller.addingExerciseController(name, type, sets, value, unit, workout_id, user_id);
        } catch (Exception e) {
            error_adding_exercise.setText("Error adding exercise");
        }
        exercise_name_text_field.clear();
        exercise_type_text_field.clear();
        sets_text_field.clear();
        value_text_field.clear();
        unit_text_field.clear();
        initialize();
    }

    public void switchToWorkoutScene(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/lab4/fitnesstracker-workout.fxml"));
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
        name_column.setCellValueFactory(new PropertyValueFactory<>("name"));
        type_column.setCellValueFactory(new PropertyValueFactory<>("type"));
        sets_column.setCellValueFactory(new PropertyValueFactory<>("sets"));
        value_column.setCellValueFactory(new PropertyValueFactory<>("value"));
        unit_column.setCellValueFactory(new PropertyValueFactory<>("unit"));

        loadExercises();
    }

    private void loadExercises() {
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        workout_id = AppData.getInstance().getWorkoutId();
        user_id = AppData.getInstance().getUserId();
        ObservableList<Exercise> exercises = FXCollections.observableArrayList(writingFromDatabase.getExerciseFromWorkout(workout_id));
        exercise_table.setItems(exercises);
    }

    public void removeExercise() {
        error_removing_exercise.setText("");
        ObservableList<Exercise> exercises, exercise;
        exercises = exercise_table.getItems();
        exercise = exercise_table.getSelectionModel().getSelectedItems();
        if (exercise.isEmpty())
            error_removing_exercise.setText("Error removing exercise");
        exercise.forEach(w -> {
            String name = w.getName();
            String type = w.getType();
            int sets = w.getSets();
            float value = w.getValue();
            String unit = w.getUnit();
            exercises.remove(w);
            controller.removingExerciseController(name, type, sets, value, unit, workout_id);
        });
    }
}