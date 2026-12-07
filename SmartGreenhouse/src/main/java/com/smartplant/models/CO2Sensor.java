package com.smartplant.models;

public class CO2Sensor extends Sensor {

    public CO2Sensor(double value) {
        super("CO₂", "ppm", value);
    }

    @Override
    public String getSensorType() {
        return "CO₂";
    }
}
