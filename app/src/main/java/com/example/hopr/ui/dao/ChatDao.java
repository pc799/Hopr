package com.example.hopr.ui.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.hopr.ui.entities.Chat;
import com.example.hopr.ui.models.Message;

import java.util.ArrayList;
import java.util.List;

@Dao
public interface ChatDao {
    @Insert
    long create(Chat chat);

    @Query("SELECT * FROM chat_table WHERE Id = :chatId")
    Chat get(Long chatId);

    @Update
    void update(Chat chat);

    @Query("SELECT * FROM chat_table")
    LiveData<List<Chat>> display();

    @Query("SELECT * FROM chat_table WHERE Id = :chatId")
    LiveData<Chat> getLiveChat(Long chatId);

    @Query("SELECT userId FROM chat_table WHERE Id = :chatId")
    long getUserId(Long chatId);
}
