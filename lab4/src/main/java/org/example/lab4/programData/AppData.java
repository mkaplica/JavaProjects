package org.example.lab4.programData;

public class AppData {
    private static AppData instance = new AppData();

    private int userId;
    private int workoutId;
    private int user_exerciseId;

    private AppData() {}

    public static AppData getInstance() {
        return instance;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getWorkoutId() {
        return workoutId;
    }

    public void setWorkoutId(int workoutId) {
        this.workoutId = workoutId;
    }

    public void setUser_exerciseId(int user_exerciseId) {
        this.user_exerciseId = user_exerciseId;
    }

    public int getUser_exerciseId() {
        return user_exerciseId;
    }
}