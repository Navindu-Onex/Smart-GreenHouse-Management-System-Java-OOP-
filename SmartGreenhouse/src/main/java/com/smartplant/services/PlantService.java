package com.smartplant.services;
import com.smartplant.models.*;
import java.util.ArrayList;
import java.util.List;

public class PlantService {
    private final List<Plant> plants = new ArrayList<>();
    private final StorageService storage;

    public PlantService(StorageService storage) {
        this.storage = storage;
        if (storage.fileExists("plants.dat")) {
            plants.addAll(storage.load("plants.dat"));
        } else {
           save();
        }
    }

    public List<Plant> getPlants() { return plants; }

    public Plant find(String id) {
        for (Plant plant : plants) {
            if (plant.getId().equalsIgnoreCase(id)) return plant;
        }
        return null;
    }

    public boolean add(Plant plant) {
        if (find(plant.getId()) != null) return false;
        plants.add(plant);
        save();
        return true;
    }

    public boolean delete(String id) {
        Plant plant = find(id);
        if (plant == null) return false;
        plants.remove(plant);
        save();
        return true;
    }

    public int countHealthy() {
        int count = 0;
        for (Plant plant : plants) if (plant.getStatus().equals("Healthy")) count++;
        return count;
    }

    public void save() {
        storage.save("plants.dat", plants);
    }
}
