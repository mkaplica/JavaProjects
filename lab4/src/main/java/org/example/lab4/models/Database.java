package org.example.lab4.models;

import java.sql.Connection;
import java.sql.Statement;

public class Database {
    public static void createDatabase(){
        Connection connection = ConnectDB.getConnection();

        String userTable = """
                CREATE TABLE IF NOT EXISTS USER (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    email TEXT UNIQUE NOT NULL
                );
            """;

        String workoutTable = """
                CREATE TABLE IF NOT EXISTS WORKOUT (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    user_id INTEGER NOT NULL,
                    FOREIGN KEY(user_id) REFERENCES USER(id) ON DELETE CASCADE,
                    UNIQUE(name, user_id)
                );
            """;

        String exerciseTable = """
                CREATE TABLE IF NOT EXISTS EXERCISE (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    type TEXT NOT NULL,
                    sets INTEGER NOT NULL,
                    value REAL NOT NULL,
                    unit TEXT NOT NULL,
                    workout_id INTEGER NOT NULL,
                    user_id INTEGER NOT NULL,
                    FOREIGN KEY(workout_id) REFERENCES WORKOUT(id) ON DELETE CASCADE,
                    FOREIGN KEY(user_id) REFERENCES USER(id) ON DELETE CASCADE,
                    UNIQUE(name, workout_id)
                );
            """;

        String sessionTable = """
                CREATE TABLE IF NOT EXISTS TRAIN_SESSION (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    date TEXT NOT NULL,
                    time INTEGER NOT NULL,
                    user_id INTEGER NOT NULL,
                    workout_id INTEGER NOT NULL,
                    FOREIGN KEY(workout_id) REFERENCES WORKOUT(id) ON DELETE CASCADE,
                    FOREIGN KEY(user_id) REFERENCES USER(id) ON DELETE CASCADE
                );
            """;

        String userExerciseTable = """
                CREATE TABLE IF NOT EXISTS USER_EXERCISE (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    goal REAL NOT NULL,
                    goal_deadline TEXT NOT NULL,
                    user_id INTEGER NOT NULL,
                    exercise_id INTEGER NOT NULL,
                    FOREIGN KEY(user_id) REFERENCES USER(id) ON DELETE CASCADE,
                    FOREIGN KEY(exercise_id) REFERENCES EXERCISE(id) ON DELETE CASCADE
                );
            """;

        String updateProgressTable = """
                CREATE TABLE IF NOT EXISTS UPDATE_PROGRESS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                value REAL NOT NULL,
                date TEXT NOT NULL,
                user_exercise_id INTEGER_NOT_NULL,
                FOREIGN KEY (user_exercise_id) REFERENCES USER_EXERCISE(id) ON DELETE CASCADE)
                """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(userTable);
            stmt.execute(workoutTable);
            stmt.execute(exerciseTable);
            stmt.execute(sessionTable);
            stmt.execute(userExerciseTable);
            stmt.execute(updateProgressTable);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectDB.closeConnection();
        }
    }
}