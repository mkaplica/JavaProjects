package org.example.lab4.programData;

public class UserExercise {
    private float goal;
    private Date goal_deadline;
    public UserExercise(float goal, Date goal_deadline){
        this.goal = goal;
        this.goal_deadline = goal_deadline;
    }

    public Date getGoal_deadline() {
        return goal_deadline;
    }

    public float getGoal() {
        return goal;
    }

    @Override
    public String toString() {
        return "Goal: " + goal + " Goal deadline: " + goal_deadline.toString();
    }
}
