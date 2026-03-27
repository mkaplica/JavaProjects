package org.example.lab4.controller;

import org.example.lab4.models.DeleteFromDatabase;
import org.example.lab4.models.InsertingToDatabase;
import org.example.lab4.programData.*;

public class Controller {

    InsertingToDatabase insertingToDatabase = new InsertingToDatabase();
    DeleteFromDatabase deleteFromDatabase = new DeleteFromDatabase();

    public void addingWorkoutsController(String name, int user_id){
        Workout workout = new Workout(name);
        user_id = AppData.getInstance().getUserId();
        insertingToDatabase.addWorkout(workout, user_id);
    }
    public void removingWorkoutsController(String name, int user_id){
        deleteFromDatabase.deleteWorkout(name, user_id);
    }
    public void addingExerciseController(String name, String type, int sets, float value, String unit, int workout_id, int user_id) throws Exception {
        Exercise exercise = new Exercise(name, type, sets, value, unit);
        InsertingToDatabase insertingToDatabase = new InsertingToDatabase();
        workout_id = AppData.getInstance().getWorkoutId();
        insertingToDatabase.addExercise(workout_id, exercise, user_id);
    }
    public void removingExerciseController(String name, String type, int sets, float value, String unit, int workout_id){
        Exercise exercise = new Exercise(name, type, sets, value, unit);
        deleteFromDatabase.deleteExercise(exercise, workout_id);
    }
    public Date parseDate (String date){
        try {
            String[] parse = date.split("-");
            int day = Integer.parseInt(parse[0]);
            int month = Integer.parseInt(parse[1]);
            int year = Integer.parseInt(parse[2]);
            return new Date(day, month, year);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public void addingTrainingSessionController(TrainSession trainSession, int workout_id, int user_id) throws Exception{
        insertingToDatabase.addTrainSession(trainSession, workout_id, user_id);
    }
    public void removingTrainSessionController(TrainSession trainSession, int user_id){
        deleteFromDatabase.deleteTrainSession(trainSession, user_id);
    }
    public void addingTrainingGoalController(UserExercise userExercise, int user_id, int exercise_id){
        insertingToDatabase.addUserExercise(userExercise, user_id, exercise_id);
    }
    public void removingTrainingGoalController(UserExercise userExercise, int user_id){
        deleteFromDatabase.deleteUserExercise(userExercise, user_id);
    }
    public void addingUpdateProgressController(UpdateProgress updateProgress, int user_exercise_id){
        insertingToDatabase.addUpdateProgress(updateProgress, user_exercise_id);
    }
}
