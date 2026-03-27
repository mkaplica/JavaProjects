package org.example.lab4.models;

import org.example.lab4.programData.*;
import org.example.lab4.programData.Date;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WritingFromDatabase {
    private Connection connection;

    public WritingFromDatabase() {
        this.connection = ConnectDB.getConnection();
    }

    public int getIdFromUser(User user) {
        String sql = "SELECT id FROM USER WHERE email = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1, user.getEmail());
            ResultSet rs = pstmt.executeQuery();
            if(rs.next())
                return rs.getInt("id");
            else
                throw new IllegalArgumentException();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public int getIdFromWorkout(Workout workout, int user_id){
        String sql = "SELECT id FROM WORKOUT WHERE name = ? AND user_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1, workout.getName());
            pstmt.setInt(2, user_id);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next())
                return rs.getInt("id");
            else
                throw new IllegalArgumentException();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
    public int getIdFromExercise(Exercise exercise, int workout_id){
        String sql = "SELECT id FROM EXERCISE WHERE name = ? AND workout_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1, exercise.getName());
            pstmt.setInt(2, workout_id);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next())
                return rs.getInt("id");
            else
                throw new IllegalArgumentException();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
    public int getIdFromExercisesFromUser(Exercise exercise, int user_id){
        String sql = "SELECT id FROM EXERCISE WHERE name = ? AND user_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1, exercise.getName());
            pstmt.setInt(2, user_id);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next())
                return rs.getInt("id");
            else
                throw new IllegalArgumentException();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
    public List<Exercise> getExercisesForUser(int user_id){
        String sql = "SELECT * FROM EXERCISE WHERE user_id = ?";
        List<Exercise> exercises = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, user_id);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                String type = rs.getString("type");
                int sets = rs.getInt("sets");
                float value = rs.getFloat("value");
                String unit = rs.getString("unit");
                exercises.add(new Exercise(name, type, sets, value, unit));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return exercises;
    }
    public List<Workout> getWorkoutsForUser(int user_id) {
        String sql = "SELECT name FROM WORKOUT WHERE user_id = ?";
        List<Workout> workouts = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, user_id);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                workouts.add(new Workout(name));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return workouts;
    }

    public List<Exercise> getExerciseFromWorkout(int workout_id){
        String sql = "SELECT * FROM EXERCISE WHERE workout_id = ?";
        List<Exercise> exercises = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, workout_id);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                String type = rs.getString("type");
                int sets = rs.getInt("sets");
                float value = rs.getFloat("value");
                String unit = rs.getString("unit");
                exercises.add(new Exercise(name, type, sets, value, unit));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return exercises;
    }

    public List<TrainSession> getTrainSessionForUser(int user_id){
        String sql = "SELECT * FROM TRAIN_SESSION WHERE user_id = ?";
        List<TrainSession> trainSessions = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, user_id);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String date = rs.getString("date");
                int time = rs.getInt("time");
                int workout_id = rs.getInt("workout_id");
                String name = getNameFromWorkout(workout_id);
                String parse[] = date.split(":");
                int day = Integer.parseInt(parse[0]);
                int month = Integer.parseInt(parse[1]);
                int year = Integer.parseInt(parse[2]);
                Date parsed_date = new Date(day, month, year);
                TrainSession trainSession = new TrainSession(parsed_date, time, name);
                trainSessions.add(trainSession);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return trainSessions;
    }
    public String getNameFromWorkout(int workout_id) {
        String sql = "SELECT name FROM WORKOUT WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, workout_id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getString("name");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int getIdFromWorkoutName(String workout_name, int user_id) {
        String sql = "SELECT id FROM WORKOUT WHERE name = ? AND user_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, workout_name);
            pstmt.setInt(2, user_id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<UserExercise> getTrainingGoalsFromUser(int user_id){
        String sql = "SELECT * FROM USER_EXERCISE WHERE user_id = ?";
        List<UserExercise> userExercises = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, user_id);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Float goal = rs.getFloat("goal");
                String date = rs.getString("goal_deadline");
                String parse[] = date.split(":");
                int day = Integer.parseInt(parse[0]);
                int month = Integer.parseInt(parse[1]);
                int year = Integer.parseInt(parse[2]);
                Date parsed_date = new Date(day, month, year);
                UserExercise userExercise = new UserExercise(goal, parsed_date);
                userExercises.add(userExercise);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return userExercises;
    }
    public int getUserExerciseId(UserExercise userExercise, int userId){
        String sql = "SELECT id FROM USER_EXERCISE WHERE goal = ? AND goal_deadline = ? AND user_id =?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setFloat(1, userExercise.getGoal());
            pstmt.setString(2, userExercise.getGoal_deadline().toString());
            pstmt.setInt(3, userId);
            ResultSet rs = pstmt.executeQuery();

            if(rs.next())
                return rs.getInt("id");

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    public List<UpdateProgress> getProgressFromUserExercise(int user_exercise_id){
        String sql = "SELECT * FROM UPDATE_PROGRESS WHERE user_exercise_id = ?";
        List<UpdateProgress>updateProgresses = new ArrayList<>();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, user_exercise_id);
            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
                float value = rs.getFloat("value");
                String date = rs.getString("date");
                String parse[] = date.split(":");
                int day = Integer.parseInt(parse[0]);
                int month = Integer.parseInt(parse[1]);
                int year = Integer.parseInt(parse[2]);
                Date parsed_date = new Date(day, month, year);
                UpdateProgress updateProgress = new UpdateProgress(value, parsed_date);
                updateProgresses.add(updateProgress);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return updateProgresses;
    }
    public UserExercise getUserExerciseFromExercise(int exercise_id){
        String sql = "SELECT * FROM USER_EXERCISE WHERE exercise_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, exercise_id);
            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {
                float goal = rs.getInt("goal");
                String date = rs.getString("goal_deadline");
                String parse[] = date.split(":");
                int day = Integer.parseInt(parse[0]);
                int month = Integer.parseInt(parse[1]);
                int year = Integer.parseInt(parse[2]);
                Date goal_deadline = new Date(day, month, year);
                return new UserExercise(goal, goal_deadline);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        };
        return null;
    }
}

