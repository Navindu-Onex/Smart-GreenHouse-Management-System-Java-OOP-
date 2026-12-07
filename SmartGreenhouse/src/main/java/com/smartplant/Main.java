package com.smartplant;

import com.smartplant.models.*;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("====================================");
        System.out.println("       SMART GREENHOUSE SYSTEM");
        System.out.println("====================================");

        // Keep showing the menu until the user selects Exit.
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> showDashboard();
                case 2 -> showSensors();
                case 3 -> plantMenu();
                case 4 -> userMenu();
                case 5 -> alertMenu();
                case 6 -> refreshSensors();
                case 0 -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        System.out.println("Thank you for using SmartGreenhouse!");
    }

    private static void showMenu() {
        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. Dashboard");
        System.out.println("2. View Sensor Readings");
        System.out.println("3. Manage Plants");
        System.out.println("4. Manage Users");
        System.out.println("5. View / Manage Alerts");
        System.out.println("6. Refresh Sensor Readings");
        System.out.println("0. Exit");
    }

    private static void showDashboard() {
        System.out.println("\n------------- DASHBOARD -------------");
        System.out.println("Total plants : " + AppServices.PLANTS.getPlants().size());
        System.out.println("Healthy plants: " + AppServices.PLANTS.countHealthy());
        System.out.println("Users         : " + AppServices.USERS.getUsers().size());
        System.out.println("Open alerts   : " + AppServices.ALERTS.activeCount());
        System.out.println("Last update   : " + AppServices.SENSORS.getLastUpdate());
    }

    private static void showSensors() {
        System.out.println("\n----------- SENSOR READINGS -----------");
        for (Sensor sensor : AppServices.SENSORS.getSensors()) {

            double minimum = 0;
            double maximum = 100000;
            // Use a simple safe range for each sensor type.
            if (sensor instanceof TemperatureSensor) { minimum = 24; maximum = 32; }
            else if (sensor instanceof HumiditySensor) { minimum = 50; maximum = 80; }
            else if (sensor instanceof LightSensor) { minimum = 400; maximum = 1600; }
            else if (sensor instanceof CO2Sensor) { maximum = 800; }
            System.out.printf("%-18s : %.2f %s (%s)%n", sensor.getSensorType(),
                    sensor.getValue(), sensor.getUnit(), sensor.getStatus(minimum, maximum));
        }
        System.out.println("Last updated: " + AppServices.SENSORS.getLastUpdate());
        System.out.println("Note: readings are simulated sample values.");
    }

    private static void plantMenu() {

        System.out.println("\n--------------- PLANTS ---------------");

        System.out.println("1. View plants  2. Add plant  3. Delete plant  0. Back");

        int choice = readInt("Choose: ");

        if (choice == 1) {
            for (Plant p : AppServices.PLANTS.getPlants()) printPlant(p);
        } else if (choice == 2) {

            String id = readText("Plant ID: ");
            String name = readText("Plant name: ");
            System.out.println("1. Indoor  2. Outdoor");
            int type = readInt("Plant type: ");
            double moisture = readDouble("Soil moisture (%): ");
            double ph = readDouble("pH: ");
            double ec = readDouble("EC: ");
            Plant plant;

            if (type == 1) plant = new IndoorPlant(id, name, moisture, ph, ec, moisture < 30 ? "Attention" : "Healthy");
            else if (type == 2) plant = new OutdoorPlant(id, name, moisture, ph, ec, moisture < 30 ? "Attention" : "Healthy");
            else { System.out.println("Invalid plant type."); return; }
            System.out.println(AppServices.PLANTS.add(plant) ? "Plant added." : "That plant ID already exists.");
        } else if (choice == 3) {
            String id = readText("Plant ID to delete: ");
            System.out.println(AppServices.PLANTS.delete(id) ? "Plant deleted." : "Plant not found.");
        }
    }

    private static void printPlant(Plant p) {
        System.out.printf("%s | %s | %s | Moisture %.1f%% | pH %.1f | EC %.1f | %s%n",
                p.getId(), p.getName(), p.getType(), p.getMoisture(), p.getPh(), p.getEc(), p.getStatus());
    }

    private static void userMenu() {
        System.out.println("\n---------------- USERS ---------------");
        System.out.println("1. View users  2. Add user  3. Delete user  0. Back");
        int choice = readInt("Choose: ");
        if (choice == 1) {
            for (User u : AppServices.USERS.getUsers())
                System.out.printf("%s | %s | %s | %s | %s%n", u.getId(), u.getName(), u.getEmail(), u.getRole(), u.getStatus());
        } else if (choice == 2) {

            String id = readText("User ID: ");
            String name = readText("Name: ");
            String email = readText("Email: ");
            System.out.println("1. Admin  2. Supe1" +
                    "rvisor");
            int role = readInt("Role: ");

            User user;
                if (role == 1) user = new Admin(id, name, email, "Active");

                else if (role == 2) user = new Supervisor(id, name, email, "Active");

                else { System.out.println("Invalid role."); return; }

                System.out.println(AppServices.USERS.add(user) ? "User added." : "That user ID already exists.");
        } else if (choice == 3) {

            String id = readText("User ID to delete: ");
            System.out.println(AppServices.USERS.delete(id) ? "User deleted." : "User not found.");
        }
    }

    private static void alertMenu() {

        System.out.println("\n---------------- ALERTS --------------");

        List<Alert> alerts = AppServices.ALERTS.getAlerts();

        if (alerts.isEmpty()) System.out.println("No alerts. Use Refresh Sensor Readings to check conditions.");

        for (Alert a : alerts)
            System.out.printf("%s | %s | %s | %s | %s%n", a.getId(), a.getSource(), a.getSeverity(), a.getStatus(), a.getDescription());
            System.out.println("1. Acknowledge  2. Resolve  0. Back");
            int choice = readInt("Choose: ");

            if (choice == 1 || choice == 2) {
                 String id = readText("Alert ID: ");
                 boolean done = choice == 1 ? AppServices.ALERTS.acknowledge(id) : AppServices.ALERTS.resolve(id);
                 System.out.println(done ? "Alert updated." : "Alert not found or cannot be updated.");
             }
    }

    private static void refreshSensors() {
        AppServices.SENSORS.refresh();
        System.out.println("Sensor readings refreshed.");
        showSensors();
    }

    private static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            }
            catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(readText(message));
            }
            catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
