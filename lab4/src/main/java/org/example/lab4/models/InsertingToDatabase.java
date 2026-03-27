package org.example.lab4.models;

import org.example.lab4.programData.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InsertingToDatabase {
    private Connection connection;

    public InsertingToDatabase() {
        this.connection = ConnectDB.getConnection();
    }

    public void addUser(User user) {
        if (userExists(user)) {
            System.out.println("User already exists: " + user.getEmail());
            return;
        }

        String sql = "INSERT INTO USER(name, email) VALUES(?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.executeUpdate();
            System.out.println("User added successfully: " + user.getEmail());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean userExists(User user) {
        String sql = "SELECT 1 FROM USER WHERE email = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getEmail());
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void addExercise(int workout_id, Exercise exercise, int user_id) throws Exception{
        String sql = "INSERT INTO EXERCISE (name, type, sets, value, unit, workout_id, user_id) VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, exercise.getName());
            pstmt.setString(2, exercise.getType());
            pstmt.setInt(3, exercise.getSets());
            pstmt.setFloat(4, exercise.getValue());
            pstmt.setString(5, exercise.getUnit());
            pstmt.setInt(6, workout_id);
            pstmt.setInt(7, user_id);
            pstmt.executeUpdate();
            System.out.println("Exercise added successfully");
        }
    }

    public void addTrainSession(TrainSession trainSession, int workoutId, int user_id) throws Exception{
        String sql = "INSERT INTO TRAIN_SESSION (date, time, user_id, workout_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, trainSession.getDate().toString());
            pstmt.setInt(2, trainSession.getTime());
            pstmt.setInt(3, user_id);
            pstmt.setInt(4, workoutId);
            pstmt.executeUpdate();
            System.out.println("Train session added successfully");
        }
    }

    public void addUserExercise(UserExercise userExercise, int user_id, int exercise_id) {
        String sql = "INSERT INTO USER_EXERCISE (goal, goal_deadline, user_id, exercise_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setFloat(1, userExercise.getGoal());
            pstmt.setString(2, userExercise.getGoal_deadline().toString());
            pstmt.setInt(3, user_id);
            pstmt.setInt(4, exercise_id);
            pstmt.executeUpdate();
            System.out.println("User exercise added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addUpdateProgress(UpdateProgress updateProgress, int user_exercise_id) {
        String sql = "INSERT INTO UPDATE_PROGRESS (value, date, user_exercise_id) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setFloat(1, updateProgress.getValue());
            pstmt.setString(2, updateProgress.getDate().toString());
            pstmt.setInt(3, user_exercise_id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addWorkout(Workout workout, int user_id) {
        String sql = "INSERT INTO WORKOUT (name, user_id) VALUES (?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, workout.getName());
            pstmt.setInt(2, user_id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}