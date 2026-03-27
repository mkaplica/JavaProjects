package org.example.lab4.programData;

public class UpdateProgress {
    private float value;
    private Date date;

    public UpdateProgress(float value, Date date){
        this.value = value;
        this.date = date;
    }

    public float getValue() {
        return value;
    }

    public Date getDate() {
        return date;
    }
}
