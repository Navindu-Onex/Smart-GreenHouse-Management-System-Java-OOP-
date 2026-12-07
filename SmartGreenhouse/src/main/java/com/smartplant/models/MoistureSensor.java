package com.smartplant.models;


public class MoistureSensor extends Sensor {

    public MoistureSensor(double value) {
        super("Soil Moisture", "%", value);
    }


    @Override
    public String getSensorType() {
        return "Soil Moisture";
    }
}
