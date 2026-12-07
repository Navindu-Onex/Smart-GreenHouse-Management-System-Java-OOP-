package com.smartplant.services;
import com.smartplant.models.Alert;
import java.util.ArrayList;
import java.util.List;

public class AlertService {
    private final List<Alert> alerts = new ArrayList<>();
    private final StorageService storage;
    private int nextId = 1;

    public AlertService(StorageService storage) {
        this.storage = storage;
        alerts.addAll(storage.load("alerts.dat"));
        for (Alert alert : alerts) {
            try {
                int number = Integer.parseInt(alert.getId().replace("AL-", ""));
                if (number >= nextId) nextId = number + 1;
            } catch (NumberFormatException ignored) { }
        }
    }
    public List<Alert> getAlerts() { return alerts; }

    public int activeCount() {
        int count = 0;
        for (Alert alert : alerts) if (!alert.getStatus().equals("Resolved")) count++;
        return count;
    }

    public void check(String source, String description, String severity, boolean abnormal) {

        Alert existing = null;
        for (Alert alert : alerts) {
            if (alert.getSource().equals(source) && !alert.getStatus().equals("Resolved")) {
                existing = alert;
                break;
            }
        }
        if (abnormal && existing == null) {
            alerts.add(new Alert(String.format("AL-%03d", nextId++), source, description, severity));
            save();
        } else if (abnormal && existing != null) {
            existing.setSeverity(severity);
            save();
        } else if (!abnormal && existing != null) {
            existing.setStatus("Resolved");
            save();
        }
    }

    public boolean acknowledge(String id) {
        Alert alert = find(id);
        if (alert == null || !alert.getStatus().equals("Active")) return false;
        alert.setStatus("Acknowledged");
        save();
        return true;
    }

    public boolean resolve(String id) {
        Alert alert = find(id);
        if (alert == null) return false;
        alert.setStatus("Resolved");
        save();
        return true;
    }

    private Alert find(String id) {
        for (Alert alert : alerts) if (alert.getId().equalsIgnoreCase(id)) return alert;
        return null;
    }

    public void save() { storage.save("alerts.dat", alerts); }
}
