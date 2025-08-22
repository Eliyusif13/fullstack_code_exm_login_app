package com.sadiqov.demo_app_with_front.model;

public class User {
    private String name;
    private String email;

    // Default constructor
    public User() {
    }

    // Parametrli constructor
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getter və Setter metodları
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}