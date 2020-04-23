package com.example.hopr.ui.entities;

import android.util.Log;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.hopr.ui.models.Message;

import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "chat_table")
public class Chat {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private long userId;

    private ArrayList<Message> messages = new ArrayList<>();

    //Constructor
    public Chat(long userId) {
        this.userId = userId;
    }

    //Getter
    public long getId() { return id; }

    public long getUserId() { return userId; }

    public ArrayList<Message> getMessages() { return messages; }

    //Setter
    public void setId(long id) { this.id = id; }

    public void setUserId(long userId) { this.userId = userId; }

    public void setMessages(ArrayList<Message> messages) { this.messages = messages; }


    public void addMessage(Message message) {
        this.messages.add(message);
    }
}
