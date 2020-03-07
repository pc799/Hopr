package com.example.hopr.ui.entities;

public class User {
    private String name, phone;

    //constructor
    public User(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    //Getter
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
