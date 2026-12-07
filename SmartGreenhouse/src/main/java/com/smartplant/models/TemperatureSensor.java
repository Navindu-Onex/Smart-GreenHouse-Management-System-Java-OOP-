package com.smartplant.models;

public class TemperatureSensor extends Sensor {

    public TemperatureSensor(double value) {
        super("Temperature", "°C", value);
    }


    @Override
    public String getSensorType() {
        return "Temperature";
    }
}
