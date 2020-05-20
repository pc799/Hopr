package com.example.hopr.ui.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_table")
public class User {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private String phone;

    private String name;

    private String UUID;

    //Constructor
    public User(String name, String phone) {
        this.phone = phone;
        this.name = name;
    }

    //Getter
    public long getId() {
        return id;
    }

    public String getPhone() {
        return phone;
    }

    public String getName() {
        return name;
    }

    public String getUUID() { return UUID; }

    //Setter
    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) { this.phone = phone; }

    public void setUUID(String UUID) { this.UUID = UUID; }
}
