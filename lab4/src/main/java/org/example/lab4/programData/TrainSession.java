package org.example.lab4.programData;

public class TrainSession extends Workout{
    private Date date;
    private int time;
    private String workout_name;

    public TrainSession(Date date, int time, String workout_name){
        super(workout_name);
        this.date = date;
        this.time = time;
        this.workout_name = workout_name;
    }

    public Date getDate() {
        return date;
    }

    public int getTime() {
        return time;
    }

    public String getWorkout_name() {
        return workout_name;
    }
}

