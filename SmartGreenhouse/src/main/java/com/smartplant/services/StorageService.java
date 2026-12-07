package com.smartplant.services;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class StorageService {
    private final Path folder = Paths.get(
            "C:\\Users\\X280\\Downloads\\SmartGreenhouse_Console_With_File_Storage\\SmartGreenhouse_Console"
    );

    public StorageService() {
        try {
            Files.createDirectories(folder);
        } catch (IOException e) {
            System.out.println("Could not create data folder: " + e.getMessage());
        }
    }

    public boolean fileExists(String fileName) {
        return Files.exists(folder.resolve(fileName));
    }

    @SuppressWarnings("unchecked")
    public <T> List<T> load(String fileName) {
        Path file = folder.resolve(fileName);
        if (!Files.exists(file)) return new ArrayList<>();

        try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(file))) {
            return (List<T>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load " + fileName + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(String fileName, List<?> values) {
        try (ObjectOutputStream output =
                     new ObjectOutputStream(Files.newOutputStream(folder.resolve(fileName)))) {
            output.writeObject(new ArrayList<>(values));
        } catch (IOException e) {
            System.out.println("Could not save " + fileName + ": " + e.getMessage());
        }
    }
}
