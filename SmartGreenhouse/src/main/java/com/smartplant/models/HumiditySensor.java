package com.smartplant.models;


public class HumiditySensor extends Sensor {

    public HumiditySensor(double value) {
        super("Humidity", "%", value);
    }

    @Override
    public String getSensorType() {
        return "Humidity";
    }
}
