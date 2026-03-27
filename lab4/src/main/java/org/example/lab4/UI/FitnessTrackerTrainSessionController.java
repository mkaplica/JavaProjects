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

public class FitnessTrackerTrainSessionController {

    private Stage stage;
    private Scene scene;
    private Parent root;
    private int user_id;
    private int workout_id;
    private String workout_name;

    @FXML
    private Label error1;

    @FXML
    private Label error2;

    @FXML
    private ChoiceBox<String> workouts_list_box;

    @FXML
    private DatePicker date_picker;

    @FXML
    private TextField time_text_field;

    @FXML
    private TableView<TrainSession> train_session_table;

    @FXML
    private TableColumn<TrainSession, String> workout_column;

    @FXML
    private TableColumn<TrainSession, String> date_column;

    @FXML
    private TableColumn<TrainSession, Integer> time_column;

    Controller controller = new Controller();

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
        workouts_list_box.getItems().addAll(loadWorkouts());
        workouts_list_box.setOnAction(this::getWorkout);
        workout_column.setCellValueFactory(new PropertyValueFactory<>("workout_name"));
        date_column.setCellValueFactory(new PropertyValueFactory<>("date"));
        time_column.setCellValueFactory(new PropertyValueFactory<>("time"));
        loadTrainSessions();
    }

    private List<String> loadWorkouts() {
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        user_id = AppData.getInstance().getUserId();
        List<Workout> workouts = writingFromDatabase.getWorkoutsForUser(user_id);
        return workouts.stream()
                .map(Workout::getName)
                .toList();
    }

    private void getWorkout(ActionEvent event){
        workout_name = workouts_list_box.getValue();
        Workout workout = new Workout(workout_name);
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        workout_id = writingFromDatabase.getIdFromWorkout(workout, user_id);
    }

    public Date getDate(){
        LocalDate local_date = date_picker.getValue();
        String date = local_date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        return controller.parseDate(date);
    }

    public int getTime(){
        return Integer.parseInt(time_text_field.getText());
    }

    public void addTrainingSession(){
        error1.setText("");
        try {
            if (!workout_name.isEmpty()) {
                TrainSession trainSession = new TrainSession(getDate(), getTime(), workout_name);
                controller.addingTrainingSessionController(trainSession, workout_id, user_id);
                initialize();
            }
        } catch (Exception e) {
            error1.setText("Error adding train session");
        }
    }
    private void loadTrainSessions(){
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        workout_id = AppData.getInstance().getWorkoutId();
        ObservableList<TrainSession> trainSessions = FXCollections.observableArrayList(writingFromDatabase.getTrainSessionForUser(user_id));
        train_session_table.setItems(trainSessions);
    }

    public void removeTrainSession() {
        error2.setText("");
        try {
            ObservableList<TrainSession> trainSessions, trainSession;
            trainSessions = train_session_table.getItems();
            trainSession = train_session_table.getSelectionModel().getSelectedItems();
            trainSession.forEach(w -> {
                String name = w.getWorkout_name();
                Date date = w.getDate();
                int time = w.getTime();
                TrainSession trainSessionObject = new TrainSession(date, time, name);
                trainSessions.remove(w);
                controller.removingTrainSessionController(trainSessionObject, user_id);
            });
        } catch (Exception e) {
            error2.setText("Error removing train session");
        }
    }
}
