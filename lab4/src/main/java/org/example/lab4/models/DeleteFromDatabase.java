package org.example.lab4.models;

import org.example.lab4.programData.Exercise;
import org.example.lab4.programData.TrainSession;
import org.example.lab4.programData.UserExercise;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteFromDatabase {
    private Connection connection;

    public DeleteFromDatabase() {
        this.connection = ConnectDB.getConnection();
    }

    public void deleteUser(int id) {
        String sql = "DELETE FROM USER WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("User deleted successfully: " + id);
            } else {
                System.out.println("No user found with email: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteWorkout(String name, int user_id){
        String sql = "DELETE FROM WORKOUT WHERE name = ? AND user_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, user_id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Workout deleted successfully: " + name);
            } else {
                System.out.println("No workout found with name: " + name + "for user ID: " + user_id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteExercise(Exercise exercise, int workout_id){
        String sql = "DELETE FROM EXERCISE WHERE name = ? AND type = ? AND sets = ? AND value = ? AND unit = ?AND workout_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, exercise.getName());
            pstmt.setString(2, exercise.getType());
            pstmt.setInt(3, exercise.getSets());
            pstmt.setFloat(4, exercise.getValue());
            pstmt.setString(5, exercise.getUnit());
            pstmt.setInt(6, workout_id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Exercise deleted successfully: " + exercise.getName());
            } else {
                System.out.println("No exercise found with name: " + exercise.getName() + "for user ID: " + workout_id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteTrainSession(TrainSession trainSession, int user_id){
        String sql = "DELETE FROM TRAIN_SESSION WHERE date = ? AND time = ? AND user_id = ? AND workout_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, trainSession.getDate().toString());
            pstmt.setInt(2, trainSession.getTime());
            pstmt.setInt(3, user_id);
            WritingFromDatabase writingFromDatabase = new WritingFromDatabase();
            int workout_id = writingFromDatabase.getIdFromWorkoutName(trainSession.getWorkout_name(), user_id);
            pstmt.setInt(4, workout_id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Train sessiojn deleted successfully");
            } else {
                System.out.println("No train session found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteUserExercise(UserExercise userExercise, int user_id){
        String sql = "DELETE FROM USER_EXERCISE WHERE goal = ? AND goal_deadline = ? AND user_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setFloat(1, userExercise.getGoal());
            pstmt.setString(2, userExercise.getGoal_deadline().toString());
            pstmt.setInt(3, user_id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("User exercise deleted successfully");
            } else {
                System.out.println("No user exercise found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
