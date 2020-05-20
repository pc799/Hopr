package com.example.hopr.ui.models;
import com.google.gson.Gson;

public class Peer {
    private String  uuid;
    private String  device_name;
    private boolean isNearby;
    private String username;
    private String phone;

    public Peer(String uuid, String device_name, String username, String phone) {
        this.uuid = uuid;
        this.device_name = device_name;
        this.username = username;
        this.phone = phone;
    }

    //Getters
    public String getDeviceName() {
        return device_name;
    }

    public String getUuid() {
        return uuid;
    }

    public boolean isNearby() {
        return isNearby;
    }

    public String getUsername() { return username; }

    public String getPhone() { return phone; }

    //Setters
    public void setNearby(boolean nearby) {
        isNearby = nearby;
    }

    public static Peer create(String json) {
        return new Gson().fromJson(json, Peer.class);
    }

    @Override
    public String toString() {
        return new Gson().toJson(this);
    }
}
