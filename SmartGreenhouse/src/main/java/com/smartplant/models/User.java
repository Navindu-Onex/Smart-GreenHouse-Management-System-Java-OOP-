package com.smartplant.models;


public class User extends Person {
    private String email;
    private String role;
    private String status;


    public User(String id, String name, String email, String role, String status) {
        super(id, name);
        this.email = email;
        this.role = role;
        this.status = status;
    }

    public String getEmail() { return email; }
    public String getStatus() { return status; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(String role) { this.role = role; }
    public void setStatus(String status) { this.status = status; }


    @Override
    public String getRole() { return role; }
}
