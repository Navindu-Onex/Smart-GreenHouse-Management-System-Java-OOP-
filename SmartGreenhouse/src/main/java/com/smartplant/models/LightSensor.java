package com.smartplant.models;

public class LightSensor extends Sensor {

    public LightSensor(double value) {
        super("Light Intensity", "lux", value);
    }

    @Override
    public String getSensorType() {
        return "Light Intensity";
    }
}
