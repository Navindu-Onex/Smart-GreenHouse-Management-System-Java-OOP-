package com.smartplant.services;
import com.smartplant.models.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class SensorService {
    private final TemperatureSensor temperature = new TemperatureSensor(27.5);
    private final HumiditySensor humidity = new HumiditySensor(65);
    private final LightSensor light = new LightSensor(850);
    private final CO2Sensor co2 = new CO2Sensor(500);

    private final List<Sensor> sensors = new ArrayList<>();

    private final PlantService plants;
    private final AlertService alerts;
    private final StorageService storage;

    private String lastUpdate = "Not updated";

    public SensorService(PlantService plants, AlertService alerts, StorageService storage) {
        this.plants = plants;
        this.alerts = alerts;
        this.storage = storage;

        sensors.add(temperature);
        sensors.add(humidity);
        sensors.add(light);
        sensors.add(co2);

        if (storage.fileExists("sensors.dat")) {

            List<Sensor> savedSensors = storage.load("sensors.dat");

            for (Sensor saved : savedSensors) {
                for (Sensor current : sensors) {
                    if (saved.getSensorType().equals(current.getSensorType())) {
                        current.setValue(saved.getValue());
                    }
                }
            }

        }
    }

    public List<Sensor> getSensors() { return sensors; }
    public String getLastUpdate() { return lastUpdate; }

    public void refresh() {

        temperature.setValue(change(temperature.getValue(), 20, 40, 0.8));
        humidity.setValue(change(humidity.getValue(), 40, 90, 1.5));
        light.setValue(change(light.getValue(), 200, 2000, 25));
        co2.setValue(change(co2.getValue(), 350, 1500, 12));

        for (Plant plant : plants.getPlants()) {
            double moisture = change(plant.getMoisture(), 15, 90, 1.2);
            plant.setMoisture(moisture);
            plant.setStatus(moisture < 30 ? "Attention" : "Healthy");
            alerts.check(plant.getName(), "Soil moisture is below the safe level",
                    "Warning", moisture < 30);
        }

        alerts.check("Temperature", "Temperature is outside the safe range", "Warning",
                temperature.getValue() < 24 || temperature.getValue() > 32);
        alerts.check("Humidity", "Humidity is outside the safe range", "Warning",
                humidity.getValue() < 50 || humidity.getValue() > 80);
        alerts.check("Light", "Light level is outside the safe range", "Warning",
                light.getValue() < 400 || light.getValue() > 1600);
        alerts.check("CO2", "CO2 level is too high", "Critical", co2.getValue() > 800);

        lastUpdate = LocalTime.now().withNano(0).toString();
        storage.save("sensors.dat", sensors);
        plants.save(); // Save moisture and plant status changes too.
    }

    private double change(double current, double minimum, double maximum, double step) {
        double result = current + (Math.random() * 2 - 1) * step;
        if (result < minimum) result = minimum;
        if (result > maximum) result = maximum;
        return result;
    }
}
