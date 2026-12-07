package com.smartplant.models;

public class Supervisor extends User {
    public Supervisor(String id, String name, String email, String status) {
        super(id, name, email, "Supervisor", status);
    }
}
