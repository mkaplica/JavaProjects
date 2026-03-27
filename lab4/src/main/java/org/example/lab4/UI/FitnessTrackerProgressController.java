package org.example.lab4.UI;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.lab4.models.WritingFromDatabase;
import org.example.lab4.programData.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FitnessTrackerProgressController {
    private Stage stage;
    private Scene scene;
    private Parent root;
    private int user_id;

    @FXML
    private ChoiceBox<Exercise> exercise_choice_box;

    @FXML
    private LineChart<Number, Number> progress_chart;

    @FXML
    private NumberAxis x_axis;

    @FXML
    private NumberAxis y_axis;

    @FXML
    private DatePicker start_date_picker;

    @FXML
    private DatePicker end_date_picker;

    @FXML
    private Label error;

    public void initialize() {
        loadExercises();

        configureXYAxisForDates();

        exercise_choice_box.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                updateChartWithSelectedDates(newValue);
            }
        });

        start_date_picker.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (exercise_choice_box.getValue() != null) {
                updateChartWithSelectedDates(exercise_choice_box.getValue());
            }
        });

        end_date_picker.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (exercise_choice_box.getValue() != null) {
                updateChartWithSelectedDates(exercise_choice_box.getValue());
            }
        });
    }

    private void updateChartWithSelectedDates(Exercise exercise) {
        error.setText("");
        LocalDate startDate = start_date_picker.getValue();
        LocalDate endDate = end_date_picker.getValue();

        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            error.setText("Select all data");
            return;
        }

        updateChart(exercise, startDate, endDate);
    }

    private void updateChart(Exercise exercise, LocalDate startDate, LocalDate endDate) {
        progress_chart.getData().clear();

        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();

        int exerciseId = writingFromDatabase.getIdFromExercisesFromUser(exercise, user_id);

        UserExercise userExercise = writingFromDatabase.getUserExerciseFromExercise(exerciseId);

        XYChart.Series<Number, Number> progressSeries = new XYChart.Series<>();
        progressSeries.setName(exercise.getName());

        XYChart.Series<Number, Number> goalSeries = new XYChart.Series<>();
        goalSeries.setName(exercise.getName() + " [goal]");

        List<UpdateProgress> updateProgresses = writingFromDatabase.getProgressFromUserExercise(
                writingFromDatabase.getUserExerciseId(userExercise, user_id)
        );

        updateProgresses.stream()
                .filter(progress -> {
                    LocalDate progressDate = progress.getDate().toLocalDate();
                    return (progressDate.isEqual(startDate) || progressDate.isAfter(startDate)) &&
                            (progressDate.isEqual(endDate) || progressDate.isBefore(endDate));
                })
                .forEach(progress -> {
                    long epochDay = progress.getDate().toLocalDate().toEpochDay();
                    progressSeries.getData().add(new XYChart.Data<>(epochDay, progress.getValue()));
                });

        long goalEpochDay = userExercise.getGoal_deadline().toLocalDate().toEpochDay();
        if ((goalEpochDay >= startDate.toEpochDay()) && (goalEpochDay <= endDate.toEpochDay())) {
            goalSeries.getData().add(new XYChart.Data<>(goalEpochDay, userExercise.getGoal()));
        }

        progress_chart.getData().add(progressSeries);
        progress_chart.getData().add(goalSeries);

        x_axis.setLowerBound(startDate.toEpochDay());
        x_axis.setUpperBound(endDate.toEpochDay());
        x_axis.setTickUnit(1);
    }

    @FXML
    private void configureXYAxisForDates() {
        x_axis.setTickLabelFormatter(new StringConverter<>() {
            @Override
            public String toString(Number epochDay) {
                return LocalDate.ofEpochDay(epochDay.longValue()).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
            }

            @Override
            public Number fromString(String string) {
                return LocalDate.parse(string, DateTimeFormatter.ofPattern("dd.MM.yyyy")).toEpochDay();
            }
        });

        x_axis.setLabel("Data");
        x_axis.setAutoRanging(false);

        y_axis.setLabel("Goal value");
        y_axis.setAutoRanging(true);
    }

    private void loadExercises() {
        user_id = AppData.getInstance().getUserId();
        WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
        ObservableList<Exercise> options = FXCollections.observableArrayList(writingFromDatabase.getExercisesForUser(user_id));
        exercise_choice_box.setItems(options);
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