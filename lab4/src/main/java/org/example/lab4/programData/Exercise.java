package org.example.lab4.programData;

public class Exercise {
    private String name;
    private String type;
    private int sets;
    private float value;
    private String unit;
    public Exercise(String name, String type, int sets, float value, String unit){
        this.name = name;
        this.type = type;
        this.sets = sets;
        this.value = value;
        this.unit = unit;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getSets() {
        return sets;
    }

    public float getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }

    @Override
    public String toString() {
        return "Exercise name: " + name;
    }
}
