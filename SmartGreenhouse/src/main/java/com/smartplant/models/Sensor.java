package com.smartplant.models;

public abstract class Sensor implements java.io.Serializable {
    private String name;
    private String unit;
    private double value;


    public Sensor(String name, String unit, double value) {
        this.name = name;
        this.unit = unit;
        this.value = value;
    }

    public String getName() { return name; }
    public String getUnit() { return unit; }
    public double getValue() { return value; }

    public void setValue(double value) { this.value = value; }

    public abstract String getSensorType();

    public String getStatus(double minimum, double maximum) {
        if (value < minimum || value > maximum) {
            return "Warning";
        }
        return "Normal";
    }
}
