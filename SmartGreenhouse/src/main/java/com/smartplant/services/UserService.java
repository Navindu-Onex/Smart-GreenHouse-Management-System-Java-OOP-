package com.smartplant.services;
import com.smartplant.models.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private final List<User> users = new ArrayList<>();
    private final StorageService storage;

    public UserService(StorageService storage) {
        this.storage = storage;
        if (storage.fileExists("users.dat")) {
            users.addAll(storage.load("users.dat"));
        } else {
            save();
        }
    }

    public List<User> getUsers() { return users; }

    public User find(String id) {
        for (User user : users) if (user.getId().equalsIgnoreCase(id)) return user;
        return null;
    }

    public boolean add(User user) {
        if (find(user.getId()) != null) return false;
        users.add(user);
        save();
        return true;
    }

    public boolean delete(String id) {
        User user = find(id);
        if (user == null) return false;
        users.remove(user);
        save();
        return true;
    }

    public void save() {
        storage.save("users.dat", users);
    }
}
