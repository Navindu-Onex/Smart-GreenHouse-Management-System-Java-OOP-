package com.smartplant;
import com.smartplant.services.*;

public class AppServices {
    public static final StorageService STORAGE = new StorageService();
    public static final PlantService PLANTS = new PlantService(STORAGE);
    public static final UserService USERS = new UserService(STORAGE);
    public static final AlertService ALERTS = new AlertService(STORAGE);
    public static final SensorService SENSORS = new SensorService(PLANTS, ALERTS, STORAGE);
}
