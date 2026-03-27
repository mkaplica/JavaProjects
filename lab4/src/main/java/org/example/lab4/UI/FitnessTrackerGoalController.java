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
import org.example.lab4.programData.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FitnessTrackerGoalController {
    private Stage stage;
    private Scene scene;
    private Parent root;

    private int user_id;
    private int user_exercise_id;
    private int exercise_id;

    @FXML
    private Label error;
    @FXML
    private TableView <UserExercise> goals_table;

    @FXML
    private TableColumn <UserExercise, Float> goal_column;

    @FXML
    private TableColumn <UserExercise, Date> goal_deadline_column;

    @FXML
    private TextField goal_text_field;

    @FXML
    private DatePicker date_picker;

    @FXML
    private DatePicker progress_date_picker;

    @FXML
    private TextField value_text_field;

    @FXML
    private ChoiceBox<Exercise> exercise_choice_box;

    Controller controller = new Controller();

    @FXML
    public void initialize() {
        goal_column.setCellValueFactory(new PropertyValueFactory<>("goal"));
        goal_deadline_column.setCellValueFactory(new PropertyValueFactory<>("goal_deadline"));
        exercise_choice_box.getItems();
        loadUserExercise();
        loadExercises();
    }

    public void switchBackToMenuScene(ActionEvent event) {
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

    public void addingTrainingGoal(){
        error.setText("");
        try {
            float goal = Float.parseFloat(goal_text_field.getText());
            Date date = getDate();
            Exercise exercise = exercise_choice_box.getValue();
            WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
            exercise_id = writingFromDatabase.getIdFromExercisesFromUser(exercise, user_id);
            AppData.getInstance().setUser_exerciseId(exercise_id);
            UserExercise userExercise = new UserExercise(goal, date);
            controller.addingTrainingGoalController(userExercise, user_id, exercise_id);
            initialize();
            goal_text_field.clear();
        } catch (Exception e) {
            error.setText("Error - invalid input");
        }
    }

    private Date getDate(){
        LocalDate local_date = date_picker.getValue();
        String date = local_date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        return controller.parseDate(date);
    }

    public void addingUpdateProgress(){
        error.setText("");
        try {
            float value = Float.parseFloat(value_text_field.getText());
            Date date = getProgressDate();
            UserExercise userExercise = goals_table.getSelectionModel().getSelectedItem();
            WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
            user_exercise_id = writingFromDatabase.getUserExerciseId(userExercise, user_id);
            UpdateProgress updateProgress = new UpdateProgress(value, date);
            controller.addingUpdateProgressController(updateProgress, user_exercise_id);
            initialize();
            value_text_field.clear();
        } catch (Exception e) {
            error.setText("Error - invalid input");
        }
    }

    private Date getProgressDate(){
        LocalDate local_date = progress_date_picker.getValue();
        String date = local_date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        return controller.parseDate(date);
    }
    private void loadExercises() {
        user_id = AppData.getInstance().getUserId();
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        List<Exercise> exercises = writingFromDatabase.getExercisesForUser(user_id); // Pobierz ćwiczenia użytkownika

        ObservableList<Exercise> exerciseOptions = FXCollections.observableArrayList(exercises);

        exercise_choice_box.setItems(exerciseOptions);
    }

    private void loadUserExercise(){
        user_id = AppData.getInstance().getUserId();
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        ObservableList<UserExercise> trainingGoals = FXCollections.observableArrayList(writingFromDatabase.getTrainingGoalsFromUser(user_id));
        goals_table.setItems(trainingGoals);
    }

    public void removeGoals(){
        error.setText("");
        try {
            ObservableList<UserExercise> userExercises, userExercise;
            userExercises = goals_table.getItems();
            userExercise = goals_table.getSelectionModel().getSelectedItems();
            userExercise.forEach(w -> {
                float goal = w.getGoal();
                Date goal_deadline = w.getGoal_deadline();
                UserExercise userExerciseObject = new UserExercise(goal, goal_deadline);
                userExercises.remove(w);
                controller.removingTrainingGoalController(userExerciseObject, user_id);
            });
        } catch (Exception e) {
            error.setText("Error - invalid input");
        }
    }
}
